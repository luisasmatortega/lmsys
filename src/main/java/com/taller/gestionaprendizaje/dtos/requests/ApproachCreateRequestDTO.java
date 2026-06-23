package com.taller.gestionaprendizaje.dtos.requests;


public record ApproachCreateRequestDTO(
        Long lessonPlanId,
        String description,
        String approachValues,
        String observableBehaviour
){
}
