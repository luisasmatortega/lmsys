package com.taller.gestionaprendizaje.dtos.responses;

import jakarta.validation.constraints.*;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record NewSchoolContextResponseDTO(
        Long id,
        Short ugel,
        String educationalInstitution,
        String headteacher,
        String teacher,
        LocalDateTime createdAt

) {
}
