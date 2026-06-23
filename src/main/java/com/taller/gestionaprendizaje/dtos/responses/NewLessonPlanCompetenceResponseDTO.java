package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Set;

@Builder
public record NewLessonPlanCompetenceResponseDTO (
        Long id,
        Long lessonPlanId,
        Long competenceId,
        //String customEvidence,
        //Set<String> instrumentNames,
        LocalDateTime createdAt
){
}
