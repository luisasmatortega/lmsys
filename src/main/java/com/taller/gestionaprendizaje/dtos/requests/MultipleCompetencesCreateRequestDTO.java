package com.taller.gestionaprendizaje.dtos.requests;

import java.util.Set;

public record MultipleCompetencesCreateRequestDTO(
    Set<SingleCompetenceCreateRequestDTO> competenceCreateRequestDTOSet
) {
}
