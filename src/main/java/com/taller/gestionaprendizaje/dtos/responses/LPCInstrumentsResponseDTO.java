package com.taller.gestionaprendizaje.dtos.responses;

import java.util.Set;

public record LPCInstrumentsResponseDTO (
        Long lessonPlanCompetenceId,
        Set<Long> instrumentsId
){
}
