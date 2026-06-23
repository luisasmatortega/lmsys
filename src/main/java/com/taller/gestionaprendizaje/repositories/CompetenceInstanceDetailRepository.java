package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.CompetenceInstanceDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompetenceInstanceDetailRepository extends
        JpaRepository<CompetenceInstanceDetail, Long> {

}
