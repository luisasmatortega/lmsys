package com.taller.gestionaprendizaje.exports.word.dto;

import com.taller.gestionaprendizaje.dtos.responses.LPMaterialCreateResponseDTO;
import lombok.Builder;

import java.util.List;

@Builder
public record LPMaterialsDTO(
        Long lessonPlanId,
        List<LPMaterialCreateResponseDTO> materials
) {
}
