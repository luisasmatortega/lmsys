package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.TeachingSequenceImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeachingSequenceImageRepository extends JpaRepository<TeachingSequenceImage, Long> {
}
