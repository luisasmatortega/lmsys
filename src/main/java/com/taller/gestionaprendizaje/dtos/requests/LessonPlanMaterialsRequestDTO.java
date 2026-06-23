package com.taller.gestionaprendizaje.dtos.requests;

import java.util.Set;

public record LessonPlanMaterialsRequestDTO (
        Long lessonPlanId,
        Set<Long> materialsId
){
}
