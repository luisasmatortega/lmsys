package com.taller.gestionaprendizaje.repositories;

import com.taller.gestionaprendizaje.entities.SchoolContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SchoolContextRepository extends JpaRepository<SchoolContext, Long> {

}
