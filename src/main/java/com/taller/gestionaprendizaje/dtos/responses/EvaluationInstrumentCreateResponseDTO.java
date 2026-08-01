package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

@Builder
public record EvaluationInstrumentCreateResponseDTO(
    String name
) {
}
