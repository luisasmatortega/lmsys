package com.taller.gestionaprendizaje.dtos.requests;

import java.time.LocalDateTime;
import java.util.Set;

public record LPCEvaluationInstrumentsRequestDTO(
        Set<Long> instrumentIds
) {
}
