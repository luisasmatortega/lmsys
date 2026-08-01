package com.taller.gestionaprendizaje.exports.word.dto;

import com.taller.gestionaprendizaje.dtos.responses.*;
import lombok.Builder;

import java.util.List;

@Builder
public record   LessonPlanExportDTO(
        SchoolContextCreateResponseDTO schoolContextResponseDTO,
        LPBasicInfoCreateResponseDTO basicInfoResponseDTO,

        List<BaseCompetencesExportDTO> baseCompetencesExportDTOS,
        List<ApproachCreateResponseDTO> approachResponseDTOS,

        List<LearningObjectiveCreateResponseDTO> learningObjectiveResponseDTOS,

        List<EvaluationCompetenceDTO> evaluationCompetenceDTOS,

        List<EvaluationInstrumentCreateResponseDTO> evaluationInstrumentNames,
        List<LPEvaluationInstrumentCreateResponseDTO> selectedEvalInstruments,

        LessonPreparationExportDTO preparationExportDTO,
        List<TeachingSequencePartCreateResponseDTO> teachingSequencePartResponseDTOS,
        List<PedagogicalObservationCreateResponseDTO> pedagogicalObservations

) {}
