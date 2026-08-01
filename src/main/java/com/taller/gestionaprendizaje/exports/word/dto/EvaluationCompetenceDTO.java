package com.taller.gestionaprendizaje.exports.word.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record EvaluationCompetenceDTO(
        String competenceDescription,
        String evidence,
        List<String> dynamicSkills,
        List<String> learningStandards,
        List<String> evaluationCriterion
) {
}
