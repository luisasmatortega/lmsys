package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.CompetenceInstanceDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewCompetenceInstanceDetailResponseDTO;
import com.taller.gestionaprendizaje.services.CompetenceInstanceDetailService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/competence-instance-detail")
@AllArgsConstructor
public class CompetenceInstanceDetailController {
    private final CompetenceInstanceDetailService competenceInstanceDetailService;

    @PostMapping
    private ResponseEntity<NewCompetenceInstanceDetailResponseDTO> createMaterial(
            @Valid @RequestBody CompetenceInstanceDetailCreateRequestDTO requestDTO
    ){
        return competenceInstanceDetailService.createCompetenceInstanceDetail(requestDTO);
    };
}
