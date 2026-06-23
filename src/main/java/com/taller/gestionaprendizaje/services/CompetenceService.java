package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.CompetenceCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewCompetenceResponseDTO;
import com.taller.gestionaprendizaje.entities.Competence;
import com.taller.gestionaprendizaje.repositories.CompetenceRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CompetenceService {
    private final CompetenceRepository competenceRepository;

    public ResponseEntity<NewCompetenceResponseDTO> createCompetence(
            @Valid CompetenceCreateRequestDTO competenceCreateRequestDTO) {
        Competence competence = Competence.builder()
                .competenceDescription(competenceCreateRequestDTO.competenceDescription())
                .competenceType(competenceCreateRequestDTO.competenceType())
                .evidence(competenceCreateRequestDTO.evidence())
                .build();

        Competence savedCompetence = competenceRepository.save(competence);

        NewCompetenceResponseDTO responseDTO = NewCompetenceResponseDTO.builder()
                .competenceDescription(savedCompetence.getCompetenceDescription())
                .competenceType(savedCompetence.getCompetenceType())
                .evidence(savedCompetence.getEvidence())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
