package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.Competence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetenceRepository extends JpaRepository<Competence, Long> {
}
