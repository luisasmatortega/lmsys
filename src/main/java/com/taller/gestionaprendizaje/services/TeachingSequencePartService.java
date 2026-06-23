package com.taller.gestionaprendizaje.services;


import com.taller.gestionaprendizaje.dtos.requests.TeachingSequencePartCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewTeachingSequencePartResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.TeachingSequenceImage;
import com.taller.gestionaprendizaje.entities.TeachingSequencePart;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import com.taller.gestionaprendizaje.repositories.TeachingSequenceImageRepository;
import com.taller.gestionaprendizaje.repositories.TeachingSequencePartRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TeachingSequencePartService {
    private final TeachingSequencePartRepository teachingSequencePartRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<NewTeachingSequencePartResponseDTO> createTeachingSequencePart(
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

        NewTeachingSequencePartResponseDTO responseDTO = NewTeachingSequencePartResponseDTO.builder()
                .lessonPlanId(lessonPlan.getId())
                .teachingSequencePartType(savedTeachingSequencePart.getTeachingSequencePartType())
                .durationMinutes(savedTeachingSequencePart.getDurationMinutes())
                .teachingSequenceContent(savedTeachingSequencePart.getTeachingSequenceContent())
                .sortOrder(savedTeachingSequencePart.getSortOrder())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }
}
