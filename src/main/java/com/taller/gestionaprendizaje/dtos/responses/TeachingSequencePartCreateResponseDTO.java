package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.TeachingSequencePartType;
import lombok.Builder;


@Builder
public record TeachingSequencePartCreateResponseDTO(
        Long lessonPlanId,
        TeachingSequencePartType teachingSequencePartType,
        Short durationMinutes,
        String teachingSequenceContent,
        Short sortOrder
) {
}
