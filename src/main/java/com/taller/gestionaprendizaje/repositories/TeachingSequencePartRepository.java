package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.TeachingSequencePart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface TeachingSequencePartRepository extends JpaRepository<TeachingSequencePart, Long> {
    List<TeachingSequencePart> findByLessonPlanId(Long lessonPlanId);
}
