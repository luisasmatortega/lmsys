package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.dtos.requests.MaterialCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.MaterialCreateResponseDTO;
import com.taller.gestionaprendizaje.services.MaterialService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/material")
@AllArgsConstructor
public class MaterialController {
    private final MaterialService materialService;

    @PostMapping
    private ResponseEntity<MaterialCreateResponseDTO> createMaterial(
            @Valid @RequestBody MaterialCreateRequestDTO requestDTO
    ){
        return materialService.createMaterial(requestDTO);
    };


}
