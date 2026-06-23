package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.LessonPlanMaterialsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.MaterialCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LessonPlanMaterialsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewMaterialResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.Material;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import com.taller.gestionaprendizaje.repositories.MaterialRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class MaterialService {
    private final MaterialRepository materialRepository;
    private final LessonPlanRepository lessonPlanRepository;

    public ResponseEntity<NewMaterialResponseDTO> createMaterial(@Valid MaterialCreateRequestDTO requestDTO) {

        Material material = Material.builder()
                .name(requestDTO.name())
                .category(requestDTO.category())
                .build();

        Material savedMaterial = materialRepository.save(material);

        NewMaterialResponseDTO responseDTO = NewMaterialResponseDTO.builder()
                .name(savedMaterial.getName())
                .category(savedMaterial.getCategory())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @Transactional
    public ResponseEntity<LessonPlanMaterialsResponseDTO> assignMaterialsToLessonPlan(
            @Valid LessonPlanMaterialsRequestDTO requestDTO
    ) {
        LessonPlan lessonPlan = lessonPlanRepository.findById(requestDTO.lessonPlanId())
                .orElseThrow(() -> new EntityNotFoundException("Lesson plan not found"));

        List<Material> materialList = materialRepository.findAllById(requestDTO.materialsId());

        lessonPlan.getMaterials().clear();
        materialList.forEach(lessonPlan::addMaterial);

        lessonPlanRepository.save(lessonPlan);

        Set<NewMaterialResponseDTO> newMaterialResponseDTOS = lessonPlan.getMaterials().stream()
                .map(material -> new NewMaterialResponseDTO(
                        material.getName(),
                        material.getCategory()
                )).collect(Collectors.toSet());

        LessonPlanMaterialsResponseDTO lessonPlanMaterialsResponseDTO =
                LessonPlanMaterialsResponseDTO.builder()
                        .lessonPlanId(requestDTO.lessonPlanId())
                        .assignedMaterials(newMaterialResponseDTOS)
                        .build();

        return ResponseEntity.status(HttpStatus.OK).body(lessonPlanMaterialsResponseDTO);
    }
}
