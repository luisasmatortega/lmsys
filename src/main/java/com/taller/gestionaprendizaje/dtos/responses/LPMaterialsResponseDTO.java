package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.util.Set;

@Builder
public record LPMaterialsResponseDTO(
        Long lessonPlanId,
        Set<MaterialCreateResponseDTO> assignedMaterials
) {
}
