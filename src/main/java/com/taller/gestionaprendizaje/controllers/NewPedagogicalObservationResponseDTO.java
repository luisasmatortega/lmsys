package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.enums.ObservationType;
import lombok.Builder;


@Builder
public record NewPedagogicalObservationResponseDTO(
        Long lessonPlanId,
        ObservationType observationType,
        String label,
        String content
) {
}
