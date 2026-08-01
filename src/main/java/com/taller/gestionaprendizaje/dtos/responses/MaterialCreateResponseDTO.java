package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

@Builder
public record MaterialCreateResponseDTO(
        String name,
        String category
) {
}
