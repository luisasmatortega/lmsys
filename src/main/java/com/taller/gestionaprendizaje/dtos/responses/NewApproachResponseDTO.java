package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

@Builder
public record NewApproachResponseDTO (
        Long lessonPlanId,
        String description,
        String approachValues,
        String observableBehaviour
){
}
