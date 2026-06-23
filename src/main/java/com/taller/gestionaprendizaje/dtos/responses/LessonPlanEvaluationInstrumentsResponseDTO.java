package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.util.Set;

@Builder
public record LessonPlanEvaluationInstrumentsResponseDTO (
        Long lessonPlanId,
        Set<NewEvaluationInstrumentResponseDTO> assignedEvaluationInstruments
){
}
