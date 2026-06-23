package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.CompetenceDetailType;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record NewCompetenceInstanceDetailResponseDTO(
        Long id,
        Long lpCompetenceId,
        CompetenceDetailType competenceDetailType,
        String description,
        LocalDateTime createdAt
) {
}
