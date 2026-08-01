package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.LPMaterialsRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.MaterialCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.aggregated.NestedLPMaterialCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPMaterialsResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPMaterialCreateResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.MaterialCreateResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.MaterialResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.LPMaterial;
import com.taller.gestionaprendizaje.entities.Material;
import com.taller.gestionaprendizaje.exports.word.dto.LPMaterialsDTO;
import com.taller.gestionaprendizaje.repositories.LessonPlanMaterialRepository;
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
    private final LessonPlanMaterialRepository lessonPlanMaterialRepository;


    // ==========================================
    // Basic CRUD Operations
    // ==========================================
    public ResponseEntity<MaterialCreateResponseDTO> createMaterial(@Valid MaterialCreateRequestDTO requestDTO) {

        Material material = Material.builder()
                .name(requestDTO.name())
                .build();

        Material savedMaterial = materialRepository.save(material);

        MaterialCreateResponseDTO responseDTO = MaterialCreateResponseDTO.builder()
                .name(savedMaterial.getName())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }



    // ==========================================
    // Document Generation Handlers
    // ==========================================



    // ==========================================
    // Aggregation Workflow Handlers
    // ==========================================
    @Transactional
    public void createAll(
            LessonPlan lessonPlan,
            List<NestedLPMaterialCreateRequestDTO> requests
    ) {
        List<LPMaterial> rows = requests.stream()
                .map(dto -> {
                    Material material = materialRepository.findById(dto.materialId())
                            .orElseThrow(() -> new EntityNotFoundException(
                                    "Material no encontrado: id=" + dto.materialId()));

                    return LPMaterial.builder()
                            .lessonPlan(lessonPlan)
                            .material(material)
                            .selected(dto.isSelected())
                            .quantity(dto.quantity())
                            .notes(dto.notes())
                            .build();
                })
                .collect(Collectors.toList());

        lessonPlanMaterialRepository.saveAll(rows);
    }


}
