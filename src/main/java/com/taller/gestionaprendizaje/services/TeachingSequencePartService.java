package com.taller.gestionaprendizaje.services;


import com.taller.gestionaprendizaje.dtos.requests.TeachingSequencePartCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.aggregated.NestedLPTeachingSequencePartCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.TeachingSequencePartCreateResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.TeachingSequenceImage;
import com.taller.gestionaprendizaje.entities.TeachingSequencePart;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import com.taller.gestionaprendizaje.repositories.TeachingSequencePartRepository;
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
public class TeachingSequencePartService {
    private final TeachingSequencePartRepository teachingSequencePartRepository;
    private final LessonPlanRepository lessonPlanRepository;


    // ==========================================
    // Basic CRUD Operations
    // ==========================================
    public ResponseEntity<TeachingSequencePartCreateResponseDTO> createTeachingSequencePart(
            @Valid TeachingSequencePartCreateRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan was not found"));

        TeachingSequencePart teachingSequencePart = TeachingSequencePart.builder()
                .lessonPlan(lessonPlan)
                .teachingSequencePartType(requestDTO.teachingSequencePartType())
                .durationMinutes(requestDTO.durationMinutes())
                .teachingSequenceContent(requestDTO.teachingSequenceContent())
                .sortOrder(requestDTO.sortOrder())
                .build();

        if (requestDTO.imagesCreateRequestDTOList() != null){
            requestDTO.imagesCreateRequestDTOList().forEach(image ->
            {
                TeachingSequenceImage teachingSequenceImage = TeachingSequenceImage.builder()
                        .filePath(image.filePath())
                        .caption(image.caption())
                        .sortOrder(image.sort_order())
                        .build();

                teachingSequencePart.addImage(teachingSequenceImage);
            });
        }

        TeachingSequencePart savedTeachingSequencePart = teachingSequencePartRepository.save(teachingSequencePart);

        TeachingSequencePartCreateResponseDTO responseDTO = TeachingSequencePartCreateResponseDTO.builder()
                .lessonPlanId(lessonPlan.getId())
                .teachingSequencePartType(savedTeachingSequencePart.getTeachingSequencePartType())
                .durationMinutes(savedTeachingSequencePart.getDurationMinutes())
                .teachingSequenceContent(savedTeachingSequencePart.getTeachingSequenceContent())
                .sortOrder(savedTeachingSequencePart.getSortOrder())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }

    // ==========================================
    // Document Generation Handlers
    // ==========================================
    public List<TeachingSequencePartCreateResponseDTO> findAllByLessonPlanId(Long lessonPlanId) {
        return teachingSequencePartRepository.findByLessonPlanId(lessonPlanId).stream()
                .map(this::convertToNewTeachingSequencePartResponseDTO)
                .collect(Collectors.toList());

    }

    private TeachingSequencePartCreateResponseDTO convertToNewTeachingSequencePartResponseDTO(TeachingSequencePart entity) {
        return TeachingSequencePartCreateResponseDTO.builder()
                .teachingSequencePartType(entity.getTeachingSequencePartType()) // Enum (INICIO, DESARROLLO, CIERRE)
                .durationMinutes(entity.getDurationMinutes())
                .teachingSequenceContent(entity.getTeachingSequenceContent())
                .sortOrder(entity.getSortOrder())
                .build();
    }



    // ==========================================
    // Aggregation Workflow Handlers
    // ==========================================
    @Transactional
    public void createAll(
            LessonPlan lessonPlan,
            List<NestedLPTeachingSequencePartCreateRequestDTO> requests
    ) {
        List<TeachingSequencePart> parts = requests.stream()
                .map(dto -> TeachingSequencePart.builder()
                        .lessonPlan(lessonPlan)
                        .teachingSequencePartType(dto.teachingSequencePartType())
                        .durationMinutes(dto.durationMinutes() != null
                                ? dto.durationMinutes().shortValue() : null)
                        .teachingSequenceContent(dto.teachingSequenceContent())
                        .sortOrder(dto.sortOrder() != null
                                ? dto.sortOrder().shortValue() : null)
                        // images intentionally omitted — MVP defers file upload,
                        // see TODO on the DTO's images field
                        .build())
                .collect(Collectors.toList());

        teachingSequencePartRepository.saveAll(parts);
    }
}
