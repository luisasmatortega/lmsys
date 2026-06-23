package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.LearningObjectiveCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLearningObjectiveResponseDTO;
import com.taller.gestionaprendizaje.entities.LearningObjective;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.repositories.LearningObjectiveRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LearningObjectiveService {
    private final LearningObjectiveRepository learningObjectiveRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<NewLearningObjectiveResponseDTO> createLearningObjective(
            @Valid LearningObjectiveCreateRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found"));

        LearningObjective learningObjective = LearningObjective.builder()
                .learningObjectiveType(requestDTO.learningObjectiveType())
                .title(requestDTO.title())
                .purpose(requestDTO.purpose())
                .lessonPlan(lessonPlan)
                .build();

        LearningObjective savedLearningObjective = learningObjectiveRepository.save(learningObjective);

        NewLearningObjectiveResponseDTO responseDTO = NewLearningObjectiveResponseDTO.builder()
                .learningObjectiveType(savedLearningObjective.getLearningObjectiveType())
                .title(savedLearningObjective.getTitle())
                .purpose(savedLearningObjective.getPurpose())
                .lessonPlanId(savedLearningObjective.getLessonPlan().getId())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
