package com.taller.gestionaprendizaje.dtos.requests;

import java.util.Set;

public record LPEvaluationInstrumentsRequestDTO(
        Long lessonPlanId,
        Set<Long> evaluationInstrumentsId
) {
}
