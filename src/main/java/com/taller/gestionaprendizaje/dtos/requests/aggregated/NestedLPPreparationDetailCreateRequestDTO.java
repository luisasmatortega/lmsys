package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import com.taller.gestionaprendizaje.enums.PreparationDetailType;

public record NestedLPPreparationDetailCreateRequestDTO (
        PreparationDetailType preparationDetailType,
        String content
){
}
