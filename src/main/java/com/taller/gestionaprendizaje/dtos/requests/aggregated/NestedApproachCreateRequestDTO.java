package com.taller.gestionaprendizaje.dtos.requests.aggregated;

public record NestedApproachCreateRequestDTO(
        String description,
        String approachValues,
        String observableBehaviour
) {
}
