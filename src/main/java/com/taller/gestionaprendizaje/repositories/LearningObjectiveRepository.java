package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LearningObjective;
import com.taller.gestionaprendizaje.services.LearningObjectiveService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearningObjectiveRepository extends JpaRepository<LearningObjective, Long> {
}
