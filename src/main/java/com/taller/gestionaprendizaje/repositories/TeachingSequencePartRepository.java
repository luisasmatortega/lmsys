package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.TeachingSequencePart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeachingSequencePartRepository extends JpaRepository<TeachingSequencePart, Long> {
}
