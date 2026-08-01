package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.aggregated.LPAggregateCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPAggregateResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.services.aggregated.LessonPlanAggregateService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/lesson-plan/aggregate")
@AllArgsConstructor
public class LessonPlanAggregateController {

    private final LessonPlanAggregateService lessonPlanAggregateService;


}
