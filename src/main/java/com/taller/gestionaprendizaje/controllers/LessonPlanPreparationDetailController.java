package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.dtos.requests.LPPreparationDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPPreparationDetailCreateResponseDTO;
import com.taller.gestionaprendizaje.services.LPPreparationDetailService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/lesson-plan-preparation-detail")
@AllArgsConstructor
public class LessonPlanPreparationDetailController
{
    private final LPPreparationDetailService lessonPlanPreparationDetailService;

    @PostMapping
    private ResponseEntity<LPPreparationDetailCreateResponseDTO> createMaterial(
            @Valid @RequestBody LPPreparationDetailCreateRequestDTO requestDTO
    ){
        return lessonPlanPreparationDetailService.createLessonPlanPreparationDetail(requestDTO);
    };
}
