package com.taller.gestionaprendizaje.dtos.requests;

public record TeachingSequenceImageCreateRequestDTO (
        String filePath,
        String caption,
        Short sort_order
){
}
