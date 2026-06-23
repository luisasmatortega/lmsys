package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.util.Set;

@Builder
public record LessonPlanMaterialsResponseDTO (
        Long lessonPlanId,
        Set<NewMaterialResponseDTO> assignedMaterials
) {
}
