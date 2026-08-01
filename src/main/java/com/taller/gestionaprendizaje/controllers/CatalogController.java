package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.dtos.responses.EvaluationInstrumentResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.MaterialResponseDTO;
import com.taller.gestionaprendizaje.services.EvaluationInstrumentService;
import com.taller.gestionaprendizaje.services.MaterialService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/catalogs")
@AllArgsConstructor
public class CatalogController {

    private final MaterialService materialService;
    private final EvaluationInstrumentService evaluationInstrumentService;



    @GetMapping("/evaluation-instruments")
    public ResponseEntity<List<EvaluationInstrumentResponseDTO>> getEvaluationInstruments() {
        return ResponseEntity.ok(evaluationInstrumentService.findAllEvaluationInstruments());
    }

}
