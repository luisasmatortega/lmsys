package com.taller.gestionaprendizaje.services;


import com.taller.gestionaprendizaje.dtos.requests.ChosenLPCRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPCEvaluationInstrumentsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPCEvidenceRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LessonPlanCompetenceCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.ChosenLPCResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPCEvidenceResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPCInstrumentsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLessonPlanCompetenceResponseDTO;
import com.taller.gestionaprendizaje.entities.*;
import com.taller.gestionaprendizaje.repositories.CompetenceRepository;
import com.taller.gestionaprendizaje.repositories.EvaluationInstrumentRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanCompetenceRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class LessonPlanCompetenceService {
    private final LessonPlanCompetenceRepository lessonPlanCompetenceRepository;
    private final LessonPlanRepository lessonPlanRepository;
    private final CompetenceRepository competenceRepository;
    private final EvaluationInstrumentRepository evaluationInstrumentRepository;

    public ResponseEntity<NewLessonPlanCompetenceResponseDTO> createLessonPlanCompetence(
            @Valid LessonPlanCompetenceCreateRequestDTO requestDTO
    ){
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found"));

        Competence competence = competenceRepository.findById(requestDTO.competenceId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found"));

        LessonPlanCompetence lessonPlanCompetence = LessonPlanCompetence.builder()
                .lessonPlan(lessonPlan)
                .competence(competence)
                .isDeveloped(false)
                .build();

        LessonPlanCompetence savedLessonCompetence = lessonPlanCompetenceRepository.save(lessonPlanCompetence);

        NewLessonPlanCompetenceResponseDTO responseDTO = NewLessonPlanCompetenceResponseDTO.builder()
                .lessonPlanId(lessonPlan.getId())
                .competenceId(competence.getId())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @Transactional
    public ResponseEntity<ChosenLPCResponseDTO> registerLPCToDevelop(@Valid ChosenLPCRequestDTO requestDTO) {
        List<Long> updatedIds = new ArrayList<>();

        requestDTO.chosenCompetences().keySet().forEach(competenceType ->
        {
            lessonPlanCompetenceRepository.resetDevelopedStatusForLessonPlan(
                    requestDTO.lessonPlanId(),
                    competenceType
            );
        });

        List<Long> allTargetCompetenceIds = requestDTO.chosenCompetences().values().stream()
                .flatMap(List::stream)
                .toList();

        for (Long competenceId : allTargetCompetenceIds){
            LessonPlanCompetence lessonPlanCompetence = lessonPlanCompetenceRepository
                    .findByLessonPlanIdAndCompetenceId(requestDTO.lessonPlanId(), competenceId)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Competence " + competenceId + " must be added first!"
                    ));

            lessonPlanCompetence.setIsDeveloped(true);
            updatedIds.add(lessonPlanCompetence.getId());
        }

        ChosenLPCResponseDTO chosenLPCResponseDTO = new ChosenLPCResponseDTO(
                "Successfully registered " + updatedIds.size() + " competences to develop.",
                updatedIds
        );

        return ResponseEntity.status(HttpStatus.OK).body(chosenLPCResponseDTO);
    }

    public ResponseEntity<LPCEvidenceResponseDTO> registerLPCEvidence(
            Long lessonPlanCompetenceId, @Valid LPCEvidenceRequestDTO lpcEvidenceRequestDTO
    ) {
        LessonPlanCompetence lessonPlanCompetence = lessonPlanCompetenceRepository.findById(lessonPlanCompetenceId)
                .orElseThrow(() -> new EntityNotFoundException("entity not found"));

        lessonPlanCompetence.setCustomEvidence(lpcEvidenceRequestDTO.customEvidence());
        lessonPlanCompetenceRepository.save(lessonPlanCompetence);

        LPCEvidenceResponseDTO response = new LPCEvidenceResponseDTO(
                lessonPlanCompetence.getId(),
                lessonPlanCompetence.getCustomEvidence()
        );

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
