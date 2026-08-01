package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import com.taller.gestionaprendizaje.enums.TeachingSequencePartType;

import java.util.List;

public record NestedLPTeachingSequencePartCreateRequestDTO (
        TeachingSequencePartType teachingSequencePartType,
        Integer durationMinutes,
        String teachingSequenceContent,
        Integer sortOrder,
        List<String> images
){
}
