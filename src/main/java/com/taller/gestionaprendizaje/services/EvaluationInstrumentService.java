package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.EvaluationInstrumentCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPEvaluationInstrumentsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.aggregated.NestedLPEvaluationInstrumentsCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.EvaluationInstrumentResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPEvaluationInstrumentsCreateResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.EvaluationInstrumentCreateResponseDTO;
import com.taller.gestionaprendizaje.entities.EvaluationInstrument;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.LPEvaluationInstrument;
import com.taller.gestionaprendizaje.repositories.EvaluationInstrumentRepository;
import com.taller.gestionaprendizaje.repositories.LPEvaluationInstrumentRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EvaluationInstrumentService {
    private final EvaluationInstrumentRepository evaluationInstrumentRepository;
    private final LessonPlanRepository lessonPlanRepository;
    private final LPEvaluationInstrumentRepository lpEvaluationInstrumentRepository;


    // ==========================================
    // Basic CRUD Operations
    // ==========================================
    public ResponseEntity<EvaluationInstrumentCreateResponseDTO> createEvaluationInstrument(
            @Valid EvaluationInstrumentCreateRequestDTO requestDTO
    ) {

        EvaluationInstrument evaluationInstrument = EvaluationInstrument.builder()
                .name(requestDTO.name())
                .build();

        EvaluationInstrument savedEvaluationInstrument =
                evaluationInstrumentRepository.save(evaluationInstrument);

        EvaluationInstrumentCreateResponseDTO responseDTO = EvaluationInstrumentCreateResponseDTO.builder()
                .name(savedEvaluationInstrument.getName())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    public ResponseEntity<LPEvaluationInstrumentsCreateResponseDTO> assignEvaluationInstrumentsToLessonPlan(
            @Valid LPEvaluationInstrumentsRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan not found"));

        List<EvaluationInstrument> evaluationInstrumentList =
                evaluationInstrumentRepository.findAllById(requestDTO.evaluationInstrumentsId());

        lessonPlan.getEvaluationInstruments().clear();
        evaluationInstrumentList.forEach(lessonPlan::addEvaluationInstrument);

        lessonPlanRepository.save(lessonPlan);

        Set<EvaluationInstrumentCreateResponseDTO> newEvaluationInstrumentResponseDTOS =
                lessonPlan.getEvaluationInstruments().stream()
                        .map(evaluationInstrument -> new EvaluationInstrumentCreateResponseDTO(
                                evaluationInstrument.getName()
                        )).collect(Collectors.toSet());

        LPEvaluationInstrumentsCreateResponseDTO responseDTO =
                LPEvaluationInstrumentsCreateResponseDTO.builder()
                        .lessonPlanId(requestDTO.lessonPlanId())
                        .assignedEvaluationInstruments(newEvaluationInstrumentResponseDTOS)
                        .build();


        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }


    // ==========================================
    // Document Generation Handlers
    // ==========================================
    public List<EvaluationInstrumentCreateResponseDTO> findEvaluationInstrumentByLessonPlanId(Long lessonPlanId) {
        return evaluationInstrumentRepository.findByLessonPlansId(lessonPlanId).stream()
                .map(this::convertToNewEvaluationInstrumentResponseDTO)
                .collect(Collectors.toList());
    }

    private EvaluationInstrumentCreateResponseDTO convertToNewEvaluationInstrumentResponseDTO(EvaluationInstrument entity) {
        return EvaluationInstrumentCreateResponseDTO.builder()
                .name(entity.getName())
                .build();
    }

//    public List<LPEvaluationInstrumentCreateResponseDTO> findByLessonPlanId(Long lessonPlanId) {
//        return lpEvaluationInstrumentRepository.findByLessonPlanId(lessonPlanId)
//                .stream()
//                .map(this::toLPEvaluationInstrumentResponseDTO)
//                .toList();
//    }

//    private LPEvaluationInstrumentCreateResponseDTO toLPEvaluationInstrumentResponseDTO(
//            LessonPlanEvaluationInstrument entity
//    ) {
//        EvaluationInstrument evalInst = entity.getEvaluationInstrument();
//
//        return LPEvaluationInstrumentCreateResponseDTO.builder()
//                .evaluationInstrumentId(evalInst.getId())
//                .name(evalInst.getName())
//                .selected(entity.getSelected())
//                .build();
//
//    }


    // ==========================================
    // Aggregation Workflow Handlers
    // ==========================================
    @Transactional
    public void createAll(
            LessonPlan lessonPlan,
            List<NestedLPEvaluationInstrumentsCreateRequestDTO> requests
    ) {
        List<LPEvaluationInstrument> rows = requests.stream()
                .map(dto -> {
                    // Category A reference — must already exist in the catalog
                    EvaluationInstrument instrument =
                            evaluationInstrumentRepository.getReferenceById(dto.evaluationInstrumentId());

                    return LPEvaluationInstrument.builder()
                            .lessonPlan(lessonPlan)
                            .evaluationInstrument(instrument)
                            .selected(dto.isSelected())
                            .build();
                })
                .toList();

        lpEvaluationInstrumentRepository.saveAll(rows);
    }

    public List<EvaluationInstrumentResponseDTO> findAllEvaluationInstruments() {
        return evaluationInstrumentRepository.findAll().stream()
                .map(evaluationInstrument -> new EvaluationInstrumentResponseDTO(
                        evaluationInstrument.getId(),
                        evaluationInstrument.getName()
                )).toList();
    }
}
