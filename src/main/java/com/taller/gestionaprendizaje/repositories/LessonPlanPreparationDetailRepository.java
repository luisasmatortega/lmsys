package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LessonPlanPreparationDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface LessonPlanPreparationDetailRepository extends JpaRepository<LessonPlanPreparationDetail, Long> {
}
