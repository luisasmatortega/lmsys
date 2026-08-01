package com.taller.gestionaprendizaje.dtos.responses;

import java.util.List;

public record MultipleCompetencesResponseDTO(
        List<CompetenceCreateResponseDTO> competences
) {
}
