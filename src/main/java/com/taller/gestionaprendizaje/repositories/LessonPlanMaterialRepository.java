package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LPMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LessonPlanMaterialRepository extends JpaRepository<LPMaterial, Long> {
    List<LPMaterial> findByLessonPlanId(Long lessonPlanId);

    List<LPMaterial> findByLessonPlanIdAndSelectedTrue(Long lessonPlanId);

    Optional<LPMaterial> findByLessonPlanIdAndMaterialId(
            Long lessonPlanId,
            Long materialId
    );

    boolean existsByLessonPlanIdAndMaterialId(
            Long lessonPlanId,
            Long materialId
    );

}
