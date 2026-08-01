package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LPPreparationDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface LessonPlanPreparationDetailRepository extends JpaRepository<LPPreparationDetail, Long> {
    List<LPPreparationDetail> findByLessonPlanId(Long lessonPlanId);
}
