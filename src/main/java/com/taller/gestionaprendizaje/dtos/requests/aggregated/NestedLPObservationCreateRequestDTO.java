package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import com.taller.gestionaprendizaje.enums.ObservationType;

public record NestedLPObservationCreateRequestDTO (
        ObservationType observationType,
        String label,
        String content
){
}
