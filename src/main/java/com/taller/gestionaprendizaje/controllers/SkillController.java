package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.dtos.requests.CompetenceCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.SkillCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewCompetenceResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewSkillResponseDTO;
import com.taller.gestionaprendizaje.services.SkillService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/skill")
@AllArgsConstructor
public class SkillController {
    private final SkillService skillService;

    @PostMapping
    public ResponseEntity<NewSkillResponseDTO> createSkill(
            @Valid @RequestBody SkillCreateRequestDTO skillCreateRequestDTO
    ){
        return skillService.createSkill(skillCreateRequestDTO);
    }
}
