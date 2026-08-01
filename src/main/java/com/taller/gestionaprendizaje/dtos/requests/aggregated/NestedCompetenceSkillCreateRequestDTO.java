package com.taller.gestionaprendizaje.dtos.requests.aggregated;

public record  NestedCompetenceSkillCreateRequestDTO (
        Long skillId,
        String notes,
        Short sortOrder
){
}
