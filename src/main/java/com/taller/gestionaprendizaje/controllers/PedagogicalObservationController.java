package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.PedagogicalObservationCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.PedagogicalObservationCreateResponseDTO;
import com.taller.gestionaprendizaje.services.PedagogicalObservationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pedagogical-observation")
@AllArgsConstructor
public class PedagogicalObservationController {
    private final PedagogicalObservationService pedagogicalObservationService;

    @PostMapping
    private ResponseEntity<PedagogicalObservationCreateResponseDTO> createPedagogicalObservation(
            @Valid @RequestBody PedagogicalObservationCreateRequestDTO requestDTO
    ){
        return pedagogicalObservationService.createPedagogicalObservation(requestDTO);
    };
}
