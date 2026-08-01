package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.responses.LPEvaluationInstrumentCreateResponseDTO;
import com.taller.gestionaprendizaje.entities.EvaluationInstrument;
import com.taller.gestionaprendizaje.entities.LPEvaluationInstrument;
import com.taller.gestionaprendizaje.repositories.LPEvaluationInstrumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LPEvaluationInstrumentService {
    private final LPEvaluationInstrumentRepository lpEvaluationInstrumentRepository;

    // ==========================================
    // Document Generation Handlers
    // ==========================================
    public List<LPEvaluationInstrumentCreateResponseDTO> findSelectedByLessonPlanId(Long lessonPlanId) {
        return lpEvaluationInstrumentRepository.findByLessonPlanIdAndSelectedTrue(lessonPlanId)
                .stream()
                .map(this::toLPEvaluationInstrumentResponseDTO)
                .toList();
    }

    private LPEvaluationInstrumentCreateResponseDTO toLPEvaluationInstrumentResponseDTO(
            LPEvaluationInstrument entity
    ) {
        EvaluationInstrument evalInst = entity.getEvaluationInstrument();

        return LPEvaluationInstrumentCreateResponseDTO.builder()
                .evaluationInstrumentId(evalInst.getId())
                .name(evalInst.getName())
                .selected(entity.getSelected())
                .build();

    }
}
