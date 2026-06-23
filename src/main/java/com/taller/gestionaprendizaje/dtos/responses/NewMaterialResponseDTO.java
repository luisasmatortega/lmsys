package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

@Builder
public record NewMaterialResponseDTO(
        String name,
        String category
) {
}
