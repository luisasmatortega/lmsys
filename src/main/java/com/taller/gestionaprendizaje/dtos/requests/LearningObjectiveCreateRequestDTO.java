package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.ObjectiveType;

public record LearningObjectiveCreateRequestDTO (
        ObjectiveType learningObjectiveType,
        String title,
        String purpose,
        Long lessonPlanId
){
}
