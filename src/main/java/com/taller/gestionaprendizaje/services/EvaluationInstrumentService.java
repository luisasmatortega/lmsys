package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.EvaluationInstrumentCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LessonPlanEvaluationInstrumentsRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LessonPlanEvaluationInstrumentsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewEvaluationInstrumentResponseDTO;
import com.taller.gestionaprendizaje.entities.EvaluationInstrument;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.Material;
import com.taller.gestionaprendizaje.repositories.EvaluationInstrumentRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EvaluationInstrumentService {
    private final EvaluationInstrumentRepository evaluationInstrumentRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<NewEvaluationInstrumentResponseDTO> createEvaluationInstrument(
            @Valid EvaluationInstrumentCreateRequestDTO requestDTO
    ) {

        EvaluationInstrument evaluationInstrument = EvaluationInstrument.builder()
                .name(requestDTO.name())
                .build();

        EvaluationInstrument savedEvaluationInstrument =
                evaluationInstrumentRepository.save(evaluationInstrument);

        NewEvaluationInstrumentResponseDTO responseDTO = NewEvaluationInstrumentResponseDTO.builder()
                .name(savedEvaluationInstrument.getName())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    public ResponseEntity<LessonPlanEvaluationInstrumentsResponseDTO> assignEvaluationInstrumentsToLessonPlan(
            @Valid LessonPlanEvaluationInstrumentsRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan not found"));

        List<EvaluationInstrument> evaluationInstrumentList =
                evaluationInstrumentRepository.findAllById(requestDTO.evaluationInstrumentsId());

        lessonPlan.getEvaluationInstruments().clear();
        evaluationInstrumentList.forEach(lessonPlan::addEvaluationInstrument);

        lessonPlanRepository.save(lessonPlan);

        Set<NewEvaluationInstrumentResponseDTO> newEvaluationInstrumentResponseDTOS =
                lessonPlan.getEvaluationInstruments().stream()
                        .map(evaluationInstrument -> new NewEvaluationInstrumentResponseDTO(
                                evaluationInstrument.getName()
                        )).collect(Collectors.toSet());

        LessonPlanEvaluationInstrumentsResponseDTO responseDTO =
                LessonPlanEvaluationInstrumentsResponseDTO.builder()
                        .lessonPlanId(requestDTO.lessonPlanId())
                        .assignedEvaluationInstruments(newEvaluationInstrumentResponseDTOS)
                        .build();


        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }
}
