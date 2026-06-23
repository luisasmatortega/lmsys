package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.ApproachCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewApproachResponseDTO;
import com.taller.gestionaprendizaje.entities.Approach;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.repositories.ApproachRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class ApproachService {
    private final ApproachRepository approachRepository;
    private final LessonPlanRepository lessonPlanRepository;



    public ResponseEntity<NewApproachResponseDTO> createApproach(@Valid ApproachCreateRequestDTO requestDTO) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found"));

        Approach approach = Approach.builder()
                .lessonPlan(lessonPlan)
                .description(requestDTO.description())
                .approachValues(requestDTO.approachValues())
                .observableBehaviour(requestDTO.observableBehaviour())
                .build();

        Approach savedApproach = approachRepository.save(approach);

        NewApproachResponseDTO responseDTO = NewApproachResponseDTO.builder()
                .lessonPlanId(savedApproach.getLessonPlan().getId())
                .description(savedApproach.getDescription())
                .approachValues(savedApproach.getApproachValues())
                .observableBehaviour(savedApproach.getObservableBehaviour())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
