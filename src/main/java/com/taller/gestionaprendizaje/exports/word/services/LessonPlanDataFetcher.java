package com.taller.gestionaprendizaje.exports.word.services;

import com.taller.gestionaprendizaje.dtos.responses.*;
import com.taller.gestionaprendizaje.exports.word.dto.*;
import com.taller.gestionaprendizaje.services.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonPlanDataFetcher {

    private final SchoolContextService schoolContextService;
    private final LPService lessonPlanService;
    private final ApproachService approachService;

    private final EvaluationInstrumentService evaluationInstrumentService;
    private final LPEvaluationInstrumentService lpEvaluationInstrumentService;
    private final TeachingSequencePartService teachingSequencePartService;
    private final PedagogicalObservationService pedagogicalObservationService;
    private final LPPreparationDetailService lessonPlanPreparationDetailService;
    private final MaterialService materialService;

    @Transactional(readOnly = true)
    public LessonPlanExportDTO getExportData(Long lessonPlanId) {








        List<EvaluationInstrumentCreateResponseDTO> evaluationInstrumentNames =
                evaluationInstrumentService.findEvaluationInstrumentByLessonPlanId(lessonPlanId);

        List<LPEvaluationInstrumentCreateResponseDTO> selectedEvaluationInstruments =
                lpEvaluationInstrumentService.findSelectedByLessonPlanId(lessonPlanId);





        List<LPPreparationDetailCreateResponseDTO> prepDetails =
                lessonPlanPreparationDetailService.findAllByLessonPlanId(lessonPlanId);



        List<TeachingSequencePartCreateResponseDTO> sequenceParts =
                teachingSequencePartService.findAllByLessonPlanId(lessonPlanId);

        List<PedagogicalObservationCreateResponseDTO> observations =
                pedagogicalObservationService.findAllByLessonPlanId(lessonPlanId);

        return LessonPlanExportDTO.builder()




                .evaluationInstrumentNames(evaluationInstrumentNames)
                .selectedEvalInstruments(selectedEvaluationInstruments)
                .teachingSequencePartResponseDTOS(sequenceParts)
                .pedagogicalObservations(observations)
                .build();
    }
}





