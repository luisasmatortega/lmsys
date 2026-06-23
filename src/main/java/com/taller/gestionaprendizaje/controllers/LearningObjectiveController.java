package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.LearningObjectiveCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLearningObjectiveResponseDTO;
import com.taller.gestionaprendizaje.services.LearningObjectiveService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/learning-objective")
@AllArgsConstructor
public class LearningObjectiveController {
    private final LearningObjectiveService learningObjectiveService;

    @PostMapping
    private ResponseEntity<NewLearningObjectiveResponseDTO> createMaterial(
            @Valid @RequestBody LearningObjectiveCreateRequestDTO requestDTO
    ){
        return learningObjectiveService.createLearningObjective(requestDTO);
    };
}
