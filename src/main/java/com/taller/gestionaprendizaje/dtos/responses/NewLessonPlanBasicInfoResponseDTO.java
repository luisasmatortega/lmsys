package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record NewLessonPlanBasicInfoResponseDTO(
    Short lessonPlanCycle,
    Short yearGroup,
    String classForm,
    Short unit,
    Short lessonNumber,
    Short hours,
    LocalDate lessonPlanDate,
    Long  schoolContextId//,
    //Long approachId
) {
}
