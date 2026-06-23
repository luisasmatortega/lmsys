package com.taller.gestionaprendizaje.dtos.requests;

import lombok.Builder;

import java.util.Set;

@Builder
public record LessonPlanCompetenceCreateRequestDTO (
        Long lessonPlanId,
        Long competenceId
        //String customEvidence,
        //Set<Long> instrumentsIds
){
}
