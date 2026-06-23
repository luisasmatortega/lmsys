package com.taller.gestionaprendizaje.dtos.requests;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MaterialCreateRequestDTO(
        @NotBlank(message = "Material name is required")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        @Column(nullable = false, length = 100)
        String name,

        @Size(max = 50, message = "Category name is too long")
        @Column(length = 50)
        String category
) {
}
