package com.taller.gestionaprendizaje.controllers;



import com.taller.gestionaprendizaje.dtos.requests.TeachingSequencePartCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.TeachingSequencePartCreateResponseDTO;
import com.taller.gestionaprendizaje.services.TeachingSequencePartService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/teaching-sequence-part")
@AllArgsConstructor
public class TeachingSequencePartController {
    private final TeachingSequencePartService teachingSequencePartService;

    @PostMapping
    private ResponseEntity<TeachingSequencePartCreateResponseDTO> createMaterial(
            @Valid @RequestBody TeachingSequencePartCreateRequestDTO requestDTO
    ){
        return teachingSequencePartService.createTeachingSequencePart(requestDTO);
    };

}
