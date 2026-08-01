package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.ApproachCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.aggregated.NestedApproachCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.ApproachCreateResponseDTO;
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

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ApproachService {
    private final ApproachRepository approachRepository;
    private final LessonPlanRepository lessonPlanRepository;

    // ==========================================
    // Basic CRUD Operations
    // ==========================================
    public ResponseEntity<ApproachCreateResponseDTO> createApproach(@Valid ApproachCreateRequestDTO requestDTO) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Entity not found"));

        Approach approach = Approach.builder()
                .description(requestDTO.description())
                .build();

        Approach savedApproach = approachRepository.save(approach);

        ApproachCreateResponseDTO responseDTO = ApproachCreateResponseDTO.builder()
                .description(savedApproach.getDescription())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }






}
