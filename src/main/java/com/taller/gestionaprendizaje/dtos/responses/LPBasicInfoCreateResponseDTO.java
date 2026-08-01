package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record LPBasicInfoCreateResponseDTO(
    Short lessonPlanCycle,
    Short yearGroup,
    String classForm,
    Short unit,
    Short lessonNumber,
    Short hours,
    LocalDate lessonPlanDate,
    Long  schoolContextId
) {
}
