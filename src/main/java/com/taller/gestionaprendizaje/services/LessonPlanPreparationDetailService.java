package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.LessonPlanPreparationDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLessonPlanPreparationDetailResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.LessonPlanPreparationDetail;
import com.taller.gestionaprendizaje.repositories.LessonPlanPreparationDetailRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LessonPlanPreparationDetailService {
    private final LessonPlanPreparationDetailRepository lessonPlanPreparationDetailRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<NewLessonPlanPreparationDetailResponseDTO> createLessonPlanPreparationDetail(
            @Valid LessonPlanPreparationDetailCreateRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan was not found"));

        LessonPlanPreparationDetail lessonPlanPreparationDetail = LessonPlanPreparationDetail.builder()
                .lessonPlan(lessonPlan)
                .preparationDetailType(requestDTO.preparationDetailType())
                .content(requestDTO.content())
                .build();

        LessonPlanPreparationDetail savedlessonPlanPreparationDetail =
                lessonPlanPreparationDetailRepository.save(lessonPlanPreparationDetail);

        NewLessonPlanPreparationDetailResponseDTO responseDTO =
                NewLessonPlanPreparationDetailResponseDTO.builder()
                        .lessonPlanId(savedlessonPlanPreparationDetail.getLessonPlan().getId())
                        .preparationDetailType(savedlessonPlanPreparationDetail.getPreparationDetailType())
                        .content(savedlessonPlanPreparationDetail.getContent())
                        .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
