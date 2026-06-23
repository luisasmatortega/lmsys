package com.taller.gestionaprendizaje.dtos.requests;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

public record SchoolContextCreateRequestDTO (
        @NotNull(message = "El número de UGEL es obligatorio")
        @Min(value = 1, message = "La UGEL debe ser como mínimo 1")
        @Max(value = 8, message = "La UGEL no puede ser mayor a 8")
        Short ugel,

        @NotBlank(message = "El nombre de la Institución Educativa es obligatorio")
        @Size(max = 255, message = "El nombre de la institución es demasiado largo")
        String educationalInstitution,

        @NotBlank(message = "El nombre del director/a es obligatorio")
        @Size(max = 255, message = "El nombre del director es demasiado largo")
        String headteacher,

        @NotBlank(message = "El nombre del docente es obligatorio")
        @Size(max = 255, message = "El nombre del docente es demasiado largo")
        String teacher

){
}
