package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.ObservationType;
import lombok.Builder;


@Builder
public record PedagogicalObservationCreateResponseDTO(
        Long lessonPlanId,
        ObservationType observationType,
        String label,
        String content
) {
}
