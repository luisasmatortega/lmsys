package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.CompetenceType;

public record CompetenceResponseDTO(
        Long id,
        String competenceDescription,
        CompetenceType competenceType,
        String evidence
) {}
