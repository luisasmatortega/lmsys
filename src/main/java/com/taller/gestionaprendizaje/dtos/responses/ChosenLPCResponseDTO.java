package com.taller.gestionaprendizaje.dtos.responses;

import java.util.List;

public record ChosenLPCResponseDTO (
        String message,
        List<Long> registeredLpcIds
){
}
