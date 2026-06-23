package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.CompetenceDetailType;
import lombok.Builder;

@Builder
public record CompetenceInstanceDetailCreateRequestDTO(
        Long lpCompetenceId,
        CompetenceDetailType competenceDetailType,
        String description
) {
}
