package com.taller.gestionaprendizaje.dtos.requests;

import com.taller.gestionaprendizaje.enums.TeachingSequencePartType;

import java.util.List;

public record TeachingSequencePartCreateRequestDTO (
        Long lessonPlanId,
        TeachingSequencePartType teachingSequencePartType,
        Short durationMinutes,
        String teachingSequenceContent,
        Short sortOrder,
        List<TeachingSequenceImageCreateRequestDTO> imagesCreateRequestDTOList
){
}
