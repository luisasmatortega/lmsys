package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.PedagogicalObservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface PedagogicalObservationRepository extends JpaRepository<PedagogicalObservation, Long> {
    List<PedagogicalObservation> findByLessonPlanId(Long lessonPlanId);
}
