package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LPEvaluationInstrument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LPEvaluationInstrumentRepository extends JpaRepository<LPEvaluationInstrument, Long> {
    List<LPEvaluationInstrument> findByLessonPlanId(Long lessonPlanId);

    List<LPEvaluationInstrument> findByLessonPlanIdAndSelectedTrue(Long lessonPlanId);

    Optional<LPEvaluationInstrument> findByLessonPlanIdAndEvaluationInstrumentId(
            Long lessonPlanId,
            Long evaluationInstrumentId
    );

    boolean existsByLessonPlanIdAndEvaluationInstrumentId(
            Long lessonPlanId,
            Long evaluationInstrumentId
    );
}
