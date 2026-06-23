package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LessonPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonPlanRepository extends JpaRepository<LessonPlan, Long> {

}
