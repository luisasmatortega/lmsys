package com.taller.gestionaprendizaje.dtos.requests.aggregated;

public record NestedLPMaterialCreateRequestDTO(
        Long materialId,
        boolean isSelected,
        short quantity,
        String notes
) {
}
