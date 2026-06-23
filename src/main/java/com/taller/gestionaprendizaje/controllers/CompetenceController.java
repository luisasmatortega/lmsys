package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.CompetenceCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewCompetenceResponseDTO;
import com.taller.gestionaprendizaje.services.CompetenceService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/competence")
@AllArgsConstructor
public class CompetenceController {
    private final CompetenceService competenceService;

    @PostMapping
    public ResponseEntity<NewCompetenceResponseDTO> createCompetence(
            @Valid @RequestBody CompetenceCreateRequestDTO competenceCreateRequestDTO
    ){
        return competenceService.createCompetence(competenceCreateRequestDTO);
    }
}
