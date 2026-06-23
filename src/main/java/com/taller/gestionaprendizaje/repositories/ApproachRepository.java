package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.Approach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApproachRepository extends JpaRepository<Approach, Long> {
}
