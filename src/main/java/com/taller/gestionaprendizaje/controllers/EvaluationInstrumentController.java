package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.EvaluationInstrumentCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.EvaluationInstrumentCreateResponseDTO;
import com.taller.gestionaprendizaje.services.EvaluationInstrumentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/evaluation-instrument")
@AllArgsConstructor
public class EvaluationInstrumentController {
    private final EvaluationInstrumentService evaluationInstrumentService;

    @PostMapping
    public ResponseEntity<EvaluationInstrumentCreateResponseDTO> createCompetence(
            @Valid @RequestBody EvaluationInstrumentCreateRequestDTO requestDTO
    ){
        return evaluationInstrumentService.createEvaluationInstrument(requestDTO);
    }
}
