package com.taller.gestionaprendizaje.dtos.requests;

import lombok.*;

import java.time.LocalDate;

@Builder
public record LPBasicInfoCreateRequestDTO(
        Short lessonPlanCycle,
        Short yearGroup,
        String classForm,
        Short unit,
        Short lessonNumber,
        Short hours,
        LocalDate lessonPlanDate,
        Long schoolContextId,
        Long approachId
) {
}
