package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.util.Set;

@Builder
public record LPEvaluationInstrumentsCreateResponseDTO(
        Long lessonPlanId,
        Set<EvaluationInstrumentCreateResponseDTO> assignedEvaluationInstruments
){
}
