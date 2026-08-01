package com.taller.gestionaprendizaje.services;


import com.taller.gestionaprendizaje.dtos.requests.LPBasicInfoCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.requests.aggregated.LPCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPBasicInfoCreateResponseDTO;
import com.taller.gestionaprendizaje.entities.LessonPlan;
import com.taller.gestionaprendizaje.entities.SchoolContext;
import com.taller.gestionaprendizaje.repositories.ApproachRepository;
import com.taller.gestionaprendizaje.repositories.LessonPlanRepository;
import com.taller.gestionaprendizaje.repositories.SchoolContextRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class LPService {
    private final LessonPlanRepository lessonPlanRepository;
    private final SchoolContextRepository schoolContextRepository;
    private final ApproachRepository approachRepository;


    // aggregated

}