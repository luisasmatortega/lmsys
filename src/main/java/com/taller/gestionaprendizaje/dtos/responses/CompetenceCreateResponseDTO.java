package com.taller.gestionaprendizaje.dtos.responses;

import com.taller.gestionaprendizaje.enums.CompetenceType;
import lombok.Builder;

@Builder
public record CompetenceCreateResponseDTO(
        String competenceDescription,
        CompetenceType competenceType,
        String evidence
){
}
