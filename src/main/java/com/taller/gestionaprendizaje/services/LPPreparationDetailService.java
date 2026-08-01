package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.LPPreparationDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.aggregated.NestedLPPreparationDetailCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPPreparationDetailCreateResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.LPPreparationDetail;
import com.taller.gestionaprendizaje.repositories.LessonPlanPreparationDetailRepository;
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
public class LPPreparationDetailService {
    private final LessonPlanPreparationDetailRepository lessonPlanPreparationDetailRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<LPPreparationDetailCreateResponseDTO> createLessonPlanPreparationDetail(
            @Valid LPPreparationDetailCreateRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan was not found"));

        LPPreparationDetail lessonPlanPreparationDetail = LPPreparationDetail.builder()
                .lessonPlan(lessonPlan)
                .preparationDetailType(requestDTO.preparationDetailType())
                .content(requestDTO.content())
                .build();

        LPPreparationDetail savedlessonPlanPreparationDetail =
                lessonPlanPreparationDetailRepository.save(lessonPlanPreparationDetail);

        LPPreparationDetailCreateResponseDTO responseDTO =
                LPPreparationDetailCreateResponseDTO.builder()
                        .lessonPlanId(savedlessonPlanPreparationDetail.getLessonPlan().getId())
                        .preparationDetailType(savedlessonPlanPreparationDetail.getPreparationDetailType())
                        .content(savedlessonPlanPreparationDetail.getContent())
                        .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    public List<LPPreparationDetailCreateResponseDTO> findAllByLessonPlanId(Long lessonPlanId) {
        return lessonPlanPreparationDetailRepository.findByLessonPlanId(lessonPlanId).stream()
                .map(this::convertToNewLessonPlanPreparationDetailResponseDTO)
                .collect(Collectors.toList());

    }

    private LPPreparationDetailCreateResponseDTO convertToNewLessonPlanPreparationDetailResponseDTO(LPPreparationDetail entity) {
        return LPPreparationDetailCreateResponseDTO.builder()
                .lessonPlanId(entity.getId())
                .preparationDetailType(entity.getPreparationDetailType()) // Enum or String depending on your schema
                .content(entity.getContent())
                .build();
    }

    // aggregated
    @Transactional
    public void createAll(LessonPlan lessonPlan, List<NestedLPPreparationDetailCreateRequestDTO> requests) {
        List<LPPreparationDetail> details = requests.stream()
                .map(dto -> LPPreparationDetail.builder()
                        .lessonPlan(lessonPlan)
                        .preparationDetailType(dto.preparationDetailType())
                        .content(dto.content())
                        .build())
                .collect(Collectors.toList());

        lessonPlanPreparationDetailRepository.saveAll(details);
    }
}
