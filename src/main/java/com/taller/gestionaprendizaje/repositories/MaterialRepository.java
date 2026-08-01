package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Set;


@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    Set<Material> findByLessonPlansId(Long lessonPlanId);
}
