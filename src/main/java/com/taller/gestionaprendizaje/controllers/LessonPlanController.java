package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.LessonPlanCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LessonPlanEvaluationInstrumentsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LessonPlanMaterialsRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LessonPlanEvaluationInstrumentsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LessonPlanMaterialsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLessonPlanBasicInfoResponseDTO;
import com.taller.gestionaprendizaje.services.EvaluationInstrumentService;
import com.taller.gestionaprendizaje.services.LessonPlanService;
import com.taller.gestionaprendizaje.services.MaterialService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/lesson-plan")
@AllArgsConstructor
public class LessonPlanController {
    private final LessonPlanService lessonPlanService;
    private final MaterialService materialService;
    private final EvaluationInstrumentService evaluationInstrumentService;

    @PostMapping("/basic")
    private ResponseEntity<NewLessonPlanBasicInfoResponseDTO> createLessonPlanBasicInfo(
            @Valid @RequestBody LessonPlanCreateRequestDTO requestDTO
    ){
        return lessonPlanService.createLessonPlanBasicInfo(requestDTO);
    };

    @PostMapping("/{lessonPlanId}/materials")
    private ResponseEntity<LessonPlanMaterialsResponseDTO> createMaterial(
            @PathVariable Long lessonPlanId,
            @Valid @RequestBody LessonPlanMaterialsRequestDTO requestDTO
    ){
        return materialService.assignMaterialsToLessonPlan(requestDTO);
    };

    @PostMapping("/{lessonPlanId}/evaluation-instruments")
    private ResponseEntity<LessonPlanEvaluationInstrumentsResponseDTO> createMaterial(
            @PathVariable Long lessonPlanId,
            @Valid @RequestBody LessonPlanEvaluationInstrumentsRequestDTO requestDTO
    ){
        return evaluationInstrumentService.assignEvaluationInstrumentsToLessonPlan(requestDTO);
    };

}
