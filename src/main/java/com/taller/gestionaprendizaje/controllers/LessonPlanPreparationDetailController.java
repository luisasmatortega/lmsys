package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.dtos.requests.LessonPlanPreparationDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLessonPlanPreparationDetailResponseDTO;
import com.taller.gestionaprendizaje.services.LessonPlanPreparationDetailService;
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
    private final LessonPlanPreparationDetailService lessonPlanPreparationDetailService;

    @PostMapping
    private ResponseEntity<NewLessonPlanPreparationDetailResponseDTO> createMaterial(
            @Valid @RequestBody LessonPlanPreparationDetailCreateRequestDTO requestDTO
    ){
        return lessonPlanPreparationDetailService.createLessonPlanPreparationDetail(requestDTO);
    };
}
