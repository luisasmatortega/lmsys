package com.taller.gestionaprendizaje.dtos.requests;


import lombok.Builder;

@Builder
public record SkillCreateRequestDTO(
        String description,
        Long competenceId
) {
}