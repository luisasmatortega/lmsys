package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.EvaluationInstrument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EvaluationInstrumentRepository extends JpaRepository<EvaluationInstrument, Long> {
}
