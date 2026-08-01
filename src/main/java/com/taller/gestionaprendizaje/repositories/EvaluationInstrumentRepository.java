package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.EvaluationInstrument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;


@Repository
public interface EvaluationInstrumentRepository extends JpaRepository<EvaluationInstrument, Long> {
    List<EvaluationInstrument> findByLessonPlansId(Long lessonPlanId);
}
