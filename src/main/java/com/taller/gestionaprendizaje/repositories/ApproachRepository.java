package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.Approach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface ApproachRepository extends JpaRepository<Approach, Long> {

}
