package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.ApproachCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewApproachResponseDTO;
import com.taller.gestionaprendizaje.services.ApproachService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/approach")
@AllArgsConstructor
public class ApproachController {
    private final ApproachService approachService;

    @PostMapping
    public ResponseEntity<NewApproachResponseDTO> createApproach(
            @Valid @RequestBody ApproachCreateRequestDTO requestDTO
    ){
        return approachService.createApproach(requestDTO);
    }
}
