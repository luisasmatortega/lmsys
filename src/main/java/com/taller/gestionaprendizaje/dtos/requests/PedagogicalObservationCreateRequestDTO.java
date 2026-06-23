package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.ObservationType;

public record PedagogicalObservationCreateRequestDTO(
        Long lessonPlanId,
        ObservationType observationType,
        String label,
        String content
) {
}
