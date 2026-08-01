package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record LPCompetenceCreateResponseDTO(
        Long id,
        Long lessonPlanId,
        Long competenceId,
        Boolean isDeveloped,
        String customEvidence,
        LocalDateTime createdAt
){
}
