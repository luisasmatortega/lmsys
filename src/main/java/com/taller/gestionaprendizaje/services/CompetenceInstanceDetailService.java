package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.CompetenceInstanceDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewCompetenceInstanceDetailResponseDTO;
import com.taller.gestionaprendizaje.entities.CompetenceInstanceDetail;
import com.taller.gestionaprendizaje.entities.LessonPlanCompetence;
import com.taller.gestionaprendizaje.repositories.CompetenceInstanceDetailRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanCompetenceRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CompetenceInstanceDetailService {
    private final CompetenceInstanceDetailRepository competenceInstanceDetailRepository;
    private final LessonPlanCompetenceRepository lessonPlanCompetenceRepository;

    public ResponseEntity<NewCompetenceInstanceDetailResponseDTO> createCompetenceInstanceDetail(
            @Valid CompetenceInstanceDetailCreateRequestDTO requestDTO
    ) {

        LessonPlanCompetence lessonPlanCompetence =
                lessonPlanCompetenceRepository.findById(requestDTO.lpCompetenceId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found"));

        CompetenceInstanceDetail competenceInstanceDetail = CompetenceInstanceDetail.builder()
                .lessonPlanCompetence(lessonPlanCompetence)
                .description(requestDTO.description())
                .competenceDetailType(requestDTO.competenceDetailType())
                .build();

        CompetenceInstanceDetail savedCompetenceInstanceDetail =
                competenceInstanceDetailRepository.save(competenceInstanceDetail);

        NewCompetenceInstanceDetailResponseDTO responseDTO = NewCompetenceInstanceDetailResponseDTO.builder()
                .id(savedCompetenceInstanceDetail.getId())
                .lpCompetenceId(savedCompetenceInstanceDetail.getLessonPlanCompetence().getId())
                .competenceDetailType(savedCompetenceInstanceDetail.getCompetenceDetailType())
                .description(savedCompetenceInstanceDetail.getDescription())
                .createdAt(savedCompetenceInstanceDetail.getCreatedAt())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
