package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.CompetenceType;

import java.util.List;
import java.util.Map;

public record ChosenLPCRequestDTO(
        Long lessonPlanId,
        Map<CompetenceType, List<Long>> chosenCompetences
) {
}
