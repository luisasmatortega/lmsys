package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.controllers.NewPedagogicalObservationResponseDTO;
import com.taller.gestionaprendizaje.dtos.requests.PedagogicalObservationCreateRequestDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.PedagogicalObservation;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import com.taller.gestionaprendizaje.repositories.PedagogicalObservationRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PedagogicalObservationService {
    private final PedagogicalObservationRepository pedagogicalObservationRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<NewPedagogicalObservationResponseDTO> createPedagogicalObservation(
            @Valid PedagogicalObservationCreateRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan not found"));

        PedagogicalObservation pedagogicalObservation = PedagogicalObservation.builder()
                .lessonPlan(lessonPlan)
                .observationType(requestDTO.observationType())
                .label(requestDTO.label())
                .content(requestDTO.content())
                .build();

        PedagogicalObservation savedPedagogicalObservation =
                pedagogicalObservationRepository.save(pedagogicalObservation);

        NewPedagogicalObservationResponseDTO responseDTO =
                NewPedagogicalObservationResponseDTO.builder()
                        .lessonPlanId(lessonPlan.getId())
                        .observationType(savedPedagogicalObservation.getObservationType())
                        .label(savedPedagogicalObservation.getLabel())
                        .content(savedPedagogicalObservation.getContent())
                        .build();


        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
