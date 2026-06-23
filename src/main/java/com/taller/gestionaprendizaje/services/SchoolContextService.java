package com.taller.gestionaprendizaje.services;

import com.taller.gestionaprendizaje.dtos.requests.SchoolContextCreateRequestDTO;
import com.taller.gestionaprendizaje.dtos.responses.NewSchoolContextResponseDTO;
import com.taller.gestionaprendizaje.entities.SchoolContext;
import com.taller.gestionaprendizaje.repositories.SchoolContextRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class SchoolContextService {
    private final SchoolContextRepository schoolContextRepository;

    public SchoolContext save(SchoolContext schoolContext){
        return schoolContextRepository.save(schoolContext);
    }

    public ResponseEntity<NewSchoolContextResponseDTO> createSchoolContext(SchoolContextCreateRequestDTO requestDTO) {
        SchoolContext schoolContext = SchoolContext.builder()
                .ugel(requestDTO.ugel())
                .educationalInstitution(requestDTO.educationalInstitution())
                .headteacher(requestDTO.headteacher())
                .teacher(requestDTO.teacher())
                .build();

        SchoolContext savedSchoolContext = schoolContextRepository.save(schoolContext);

        NewSchoolContextResponseDTO responseDTO = NewSchoolContextResponseDTO.builder()
                .id(savedSchoolContext.getId())
                .ugel(savedSchoolContext.getUgel())
                .educationalInstitution(savedSchoolContext.getEducationalInstitution())
                .headteacher(savedSchoolContext.getHeadteacher())
                .teacher(savedSchoolContext.getTeacher())
                .createdAt(savedSchoolContext.getCreatedAt())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
