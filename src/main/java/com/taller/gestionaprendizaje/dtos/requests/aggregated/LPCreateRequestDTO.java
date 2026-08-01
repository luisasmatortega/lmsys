package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record LPCreateRequestDTO(
        Short lessonPlanCycle,
        Short yearGroup,
        String classForm,
        Short unit,
        Short lessonNumber,
        Short hours,
        LocalDate lessonPlanDate,
        Long schoolContextId
){
}
