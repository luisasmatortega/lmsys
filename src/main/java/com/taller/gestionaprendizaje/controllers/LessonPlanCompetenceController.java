package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.dtos.requests.ChosenLPCRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPCEvaluationInstrumentsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LPCEvidenceRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.LessonPlanCompetenceCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.ChosenLPCResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPCEvidenceResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPCInstrumentsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLessonPlanCompetenceResponseDTO;
import com.taller.gestionaprendizaje.services.LessonPlanCompetenceService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/lesson-plan-competence")
@AllArgsConstructor
public class LessonPlanCompetenceController {
    private final LessonPlanCompetenceService lessonPlanCompetenceService;


    // user selects which competences will be present in the LP
    @PostMapping
    private ResponseEntity<NewLessonPlanCompetenceResponseDTO> createMaterial(
            @Valid @RequestBody LessonPlanCompetenceCreateRequestDTO requestDTO
    ){
        return lessonPlanCompetenceService.createLessonPlanCompetence(requestDTO);
    };

    // user selects which competences will be developed
    @PatchMapping("/development")
    private ResponseEntity<ChosenLPCResponseDTO> registerLPCToDevelop(
            @Valid @RequestBody ChosenLPCRequestDTO requestDTO
    ){
        return lessonPlanCompetenceService.registerLPCToDevelop(requestDTO);
    };

    // user sends the custom evidence for the competences
    @PatchMapping("/{lessonPlanCompetenceId}/evidence")
    private ResponseEntity<LPCEvidenceResponseDTO> registerLPCEvidence(
            @PathVariable Long lessonPlanCompetenceId,
            @Valid @RequestBody LPCEvidenceRequestDTO lpcEvidenceRequestDTO

    ){
        return lessonPlanCompetenceService.registerLPCEvidence(lessonPlanCompetenceId, lpcEvidenceRequestDTO);
    };

}
