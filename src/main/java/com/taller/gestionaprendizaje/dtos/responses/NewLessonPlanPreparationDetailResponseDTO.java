package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.PreparationDetailType;
import lombok.Builder;

@Builder
public record NewLessonPlanPreparationDetailResponseDTO (
        Long lessonPlanId,
        PreparationDetailType preparationDetailType,
        String content
){
}
