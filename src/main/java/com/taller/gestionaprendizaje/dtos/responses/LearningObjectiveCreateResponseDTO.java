package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.ObjectiveType;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record LearningObjectiveCreateResponseDTO(
        Long id,
        ObjectiveType learningObjectiveType,
        String title,
        String purpose,
        Long lessonPlanId,
        LocalDateTime createdAt
) {
}
