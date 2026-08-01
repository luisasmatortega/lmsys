package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record SkillCreateResponseDTO(
        Long id,
        String description,
        Long competenceId,
        LocalDateTime createdAt
) {
}
