package com.taller.gestionaprendizaje.dtos.responses;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record SchoolContextCreateResponseDTO(
        Long id,
        Short ugel,
        String educationalInstitution,
        String headteacher,
        String teacher,
        LocalDateTime createdAt

) {
}
