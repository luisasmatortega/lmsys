package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

@Builder
public record LPMaterialCreateResponseDTO(
        Long materialId,
        String name,
        String category,
        Boolean selected,
        Short quantity,
        String notes
) {
}
