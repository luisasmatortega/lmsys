package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import com.taller.gestionaprendizaje.enums.CompetenceDetailType;

public record NestedCompetenceDetailCreateRequestDTO (
        CompetenceDetailType competenceDetailType,
        String description
){
}
