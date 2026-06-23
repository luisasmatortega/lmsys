package com.taller.gestionaprendizaje.services;


import com.taller.gestionaprendizaje.repositories.TeachingSequenceImageRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TeachingSequenceImageService {
    private final TeachingSequenceImageRepository teachingSequenceImageRepository;
}
