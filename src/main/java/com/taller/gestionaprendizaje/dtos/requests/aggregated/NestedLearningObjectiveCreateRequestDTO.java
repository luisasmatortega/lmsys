package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import com.taller.gestionaprendizaje.enums.ObjectiveType;

public record NestedLearningObjectiveCreateRequestDTO (
        ObjectiveType learningObjectiveType,
        String title,
        String purpose
){
}
