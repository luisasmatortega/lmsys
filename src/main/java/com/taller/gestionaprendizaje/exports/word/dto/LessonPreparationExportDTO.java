package com.taller.gestionaprendizaje.exports.word.dto;

import com.taller.gestionaprendizaje.dtos.responses.LPPreparationDetailCreateResponseDTO;
import lombok.Builder;

import java.util.List;

@Builder
public record LessonPreparationExportDTO(
        List<String> activeMaterialNames,
        List<LPPreparationDetailCreateResponseDTO> preparationDetails
) {
}
