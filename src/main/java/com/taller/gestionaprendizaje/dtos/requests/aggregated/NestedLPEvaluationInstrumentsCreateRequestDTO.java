package com.taller.gestionaprendizaje.dtos.requests.aggregated;

public record NestedLPEvaluationInstrumentsCreateRequestDTO(
        Long evaluationInstrumentId,
        Boolean isSelected
) {
}
