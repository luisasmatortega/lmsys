package com.taller.gestionaprendizaje.services;


import com.taller.gestionaprendizaje.dtos.requests.LessonPlanCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewApproachResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewLessonPlanBasicInfoResponseDTO;
import com.taller.gestionaprendizaje.entities.Approach;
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

@Service
@AllArgsConstructor
public class LessonPlanService {
    private final LessonPlanRepository lessonPlanRepository;
    private final SchoolContextRepository schoolContextRepository;
    private final ApproachRepository approachRepository;


    public ResponseEntity<NewLessonPlanBasicInfoResponseDTO> createLessonPlanBasicInfo(
            @Valid LessonPlanCreateRequestDTO requestDTO
    ) {
        SchoolContext schoolContext = schoolContextRepository.findById(requestDTO.schoolContextId())
                .orElseThrow(() -> new EntityNotFoundException("School Context no encontrado"));

//        Approach approach = approachRepository.findById(requestDTO.approachId())
//                .orElseThrow(() -> new EntityNotFoundException("School Context no encontrado"));

        LessonPlan lessonPlan = LessonPlan.builder()
                .lessonPlanCycle(requestDTO.lessonPlanCycle())
                .yearGroup(requestDTO.yearGroup())
                .classForm(requestDTO.classForm())
                .unit(requestDTO.unit())
                .lessonNumber(requestDTO.lessonNumber())
                .hours(requestDTO.hours())
                .lessonPlanDate(requestDTO.lessonPlanDate())
                .schoolContext(schoolContext)
                //.approach(approach)
                .build();

        LessonPlan savedLessonPlan = lessonPlanRepository.save(lessonPlan);

        NewLessonPlanBasicInfoResponseDTO responseDTO = NewLessonPlanBasicInfoResponseDTO.builder()
                .lessonPlanCycle(requestDTO.lessonPlanCycle())
                .yearGroup(requestDTO.yearGroup())
                .classForm(requestDTO.classForm())
                .unit(requestDTO.unit())
                .lessonNumber(requestDTO.lessonNumber())
                .hours(requestDTO.hours())
                .lessonPlanDate(requestDTO.lessonPlanDate())
                .schoolContextId(schoolContext.getId())
                //.approachId(approach.getId())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
