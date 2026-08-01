package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LessonPlan;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LessonPlanRepository extends JpaRepository<LessonPlan, Long> {


}
