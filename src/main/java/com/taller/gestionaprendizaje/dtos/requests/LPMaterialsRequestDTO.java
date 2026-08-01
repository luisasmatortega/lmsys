package com.taller.gestionaprendizaje.dtos.requests;

import java.util.Set;

public record LPMaterialsRequestDTO(
        Long lessonPlanId,
        Set<Long> materialsId
){
}
