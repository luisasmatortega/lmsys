package com.taller.gestionaprendizaje.dtos.requests.aggregated;

import java.util.List;

public record LPAggregateCreateRequestDTO(
        LPCreateRequestDTO lessonPlan,
        List<NestedApproachCreateRequestDTO> approaches,
        List<NestedLPCompetenceCreateRequestDTO> competences,
        List<NestedLearningObjectiveCreateRequestDTO> learningObjectives,
        List<NestedLPEvaluationInstrumentsCreateRequestDTO> evaluationInstruments,
        List<NestedLPPreparationDetailCreateRequestDTO> preparationDetails,
        List<NestedLPMaterialCreateRequestDTO> materials,
        List<NestedLPTeachingSequencePartCreateRequestDTO> teachingSequenceParts,
        List<NestedLPObservationCreateRequestDTO> observations
) {
}
