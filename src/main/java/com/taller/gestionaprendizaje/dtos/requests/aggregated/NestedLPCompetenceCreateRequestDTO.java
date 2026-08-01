package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import java.util.List;

public record NestedLPCompetenceCreateRequestDTO (
        Long competenceId,
        String customEvidence,
        Boolean isDeveloped,
        List<NestedCompetenceDetailCreateRequestDTO> details,
        List<NestedCompetenceSkillCreateRequestDTO> selectedSkills
){
}
