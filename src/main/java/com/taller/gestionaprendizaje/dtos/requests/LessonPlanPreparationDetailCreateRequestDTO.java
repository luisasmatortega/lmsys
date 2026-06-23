package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.PreparationDetailType;

public record LessonPlanPreparationDetailCreateRequestDTO (
        Long lessonPlanId,
        PreparationDetailType preparationDetailType,
        String content
){}
