package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.SkillCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewCompetenceResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewSkillResponseDTO;
import com.taller.gestionaprendizaje.entities.Competence;
import com.taller.gestionaprendizaje.entities.Skill;
import com.taller.gestionaprendizaje.repositories.CompetenceRepository;
import com.taller.gestionaprendizaje.repositories.SkillRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class SkillService {
    private final SkillRepository skillRepository;
    private final CompetenceRepository competenceRepository;

    public ResponseEntity<NewSkillResponseDTO> createSkill(
            @Valid SkillCreateRequestDTO skillCreateRequestDTO
    ) {
        Competence competence = competenceRepository.findById(skillCreateRequestDTO.competenceId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found."));


        Skill skill = Skill.builder()
                .description(skillCreateRequestDTO.description())
                .competence(competence)
                .build();

        Skill savedSkill = skillRepository.save(skill);

        NewSkillResponseDTO responseDTO = NewSkillResponseDTO.builder()
                .description(savedSkill.getDescription())
                .competenceId(savedSkill.getCompetence().getId())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }
}
