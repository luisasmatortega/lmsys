package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.aggregated.NestedLPObservationCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.PedagogicalObservationCreateResponseDTO;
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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PedagogicalObservationService {
    private final PedagogicalObservationRepository pedagogicalObservationRepository;
    private final LessonPlanRepository lessonPlanRepository;


    // ==========================================
    // Basic CRUD Operations
    // ==========================================
    public ResponseEntity<PedagogicalObservationCreateResponseDTO> createPedagogicalObservation(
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

        PedagogicalObservationCreateResponseDTO responseDTO =
                PedagogicalObservationCreateResponseDTO.builder()
                        .lessonPlanId(lessonPlan.getId())
                        .observationType(savedPedagogicalObservation.getObservationType())
                        .label(savedPedagogicalObservation.getLabel())
                        .content(savedPedagogicalObservation.getContent())
                        .build();


        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }


    // ==========================================
    // Document Generation Handlers
    // ==========================================
    @Transactional(readOnly = true)
    public List<PedagogicalObservationCreateResponseDTO> findAllByLessonPlanId(Long lessonPlanId) {
        return pedagogicalObservationRepository.findByLessonPlanId(lessonPlanId).stream()
                .map(this::convertToNewPedagogicalObservationResponseDTO)
                .collect(Collectors.toList());
    }

    private PedagogicalObservationCreateResponseDTO convertToNewPedagogicalObservationResponseDTO(PedagogicalObservation entity) {
        return PedagogicalObservationCreateResponseDTO.builder()
                .lessonPlanId(entity.getId())
                .observationType(entity.getObservationType()) // Enum or String depending on your entity field type
                .label(entity.getLabel())
                .content(entity.getContent())
                .build();
    }

    // ==========================================
    // Aggregation Workflow Handlers
    // ==========================================
    @Transactional
    public void createAll(LessonPlan lessonPlan, List<NestedLPObservationCreateRequestDTO> requests) {
        List<PedagogicalObservation> observations = requests.stream()
                .map(dto -> PedagogicalObservation.builder()
                        .lessonPlan(lessonPlan)
                        .observationType(dto.observationType())
                        .label(dto.label())
                        .content(dto.content())
                        .build())
                .collect(Collectors.toList()    );

        pedagogicalObservationRepository.saveAll(observations);
    }
}
