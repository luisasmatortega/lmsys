package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.CompetenceType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;

public record CompetenceCreateRequestDTO(
        String competenceDescription,
        CompetenceType competenceType,
        String evidence
) {
}
