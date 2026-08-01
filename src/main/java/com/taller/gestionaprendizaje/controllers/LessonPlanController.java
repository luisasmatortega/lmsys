package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.LPBasicInfoCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPEvaluationInstrumentsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPMaterialsRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPEvaluationInstrumentsCreateResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPMaterialsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPBasicInfoCreateResponseDTO;
import com.taller.gestionaprendizaje.services.EvaluationInstrumentService;
import com.taller.gestionaprendizaje.services.LPService;
import com.taller.gestionaprendizaje.services.MaterialService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/lesson-plan")
@AllArgsConstructor
public class LessonPlanController {
    private final LPService lessonPlanService;
    private final MaterialService materialService;
    private final EvaluationInstrumentService evaluationInstrumentService;




    @PostMapping("/{lessonPlanId}/evaluation-instruments")
    private ResponseEntity<LPEvaluationInstrumentsCreateResponseDTO> createMaterial(
            @PathVariable Long lessonPlanId,
            @Valid @RequestBody LPEvaluationInstrumentsRequestDTO requestDTO
    ){
        return evaluationInstrumentService.assignEvaluationInstrumentsToLessonPlan(requestDTO);
    };

}
