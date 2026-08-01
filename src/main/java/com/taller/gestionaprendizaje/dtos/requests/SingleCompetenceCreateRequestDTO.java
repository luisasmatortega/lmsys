package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.CompetenceType;
import lombok.Builder;

@Builder
public record SingleCompetenceCreateRequestDTO(
        String competenceDescription,
        CompetenceType competenceType,
        String evidence
) {
}
