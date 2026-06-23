package com.taller.gestionaprendizaje.dtos.requests;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;

@Builder
public record LessonPlanCreateRequestDTO(
        Short lessonPlanCycle,
        Short yearGroup,
        String classForm,
        Short unit,
        Short lessonNumber,
        Short hours,
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate lessonPlanDate,
        Long schoolContextId//,
        //Long approachId
) {
}
