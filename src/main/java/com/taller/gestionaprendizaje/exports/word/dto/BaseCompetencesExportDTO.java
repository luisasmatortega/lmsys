package com.taller.gestionaprendizaje.exports.word.dto;

import com.taller.gestionaprendizaje.enums.CompetenceType;
import lombok.Builder;

@Builder
public record BaseCompetencesExportDTO(
        Long competenceId,
        String competenceDescription,
        CompetenceType competenceType,
        Boolean isDeveloped,
        String evidence
) {

}
