package com.taller.gestionaprendizaje.dtos.requests;

import java.util.Set;

public record LessonPlanEvaluationInstrumentsRequestDTO(
        Long lessonPlanId,
        Set<Long> evaluationInstrumentsId
) {
}
