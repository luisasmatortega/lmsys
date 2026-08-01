package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

@Builder
public record LPEvaluationInstrumentCreateResponseDTO(
        Long evaluationInstrumentId,
        String name,
        Boolean selected
) {
}
