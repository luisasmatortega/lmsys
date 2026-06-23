package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.LessonPlanCompetence;
import com.taller.gestionaprendizaje.enums.CompetenceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LessonPlanCompetenceRepository extends JpaRepository<LessonPlanCompetence, Long> {

    Optional<LessonPlanCompetence> findByLessonPlanIdAndCompetenceId(Long aLong, Long competenceId);

    @Modifying
    @Query("UPDATE LessonPlanCompetence lpc SET lpc.isDeveloped = false " +
            "WHERE lpc.lessonPlan.id = :lessonPlanId AND lpc.competence.competenceType = :type")
    void    resetDevelopedStatusForLessonPlan(Long lessonPlanId, CompetenceType type);
}
