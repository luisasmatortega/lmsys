package com.taller.gestionaprendizaje.dtos.requests;

import lombok.Builder;

@Builder
public record LPCompetenceCreateRequestDTO(
        Long lessonPlanId,
        Long competenceId,
        String customEvidence,
        Boolean isDeveloped
){
}
