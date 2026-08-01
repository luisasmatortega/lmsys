package com.taller.gestionaprendizaje.controllers;

import com.taller.gestionaprendizaje.dtos.requests.SchoolContextCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.SchoolContextCreateResponseDTO;
import com.taller.gestionaprendizaje.services.SchoolContextService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/school-context")
@AllArgsConstructor
public class SchoolContextController {
    private final SchoolContextService schoolContextService;

    @PostMapping
    public ResponseEntity<SchoolContextCreateResponseDTO> createNewSchoolContext(
            @Valid @RequestBody SchoolContextCreateRequestDTO requestDTO
            ){
        return schoolContextService.createSchoolContext(requestDTO);
    }
}
