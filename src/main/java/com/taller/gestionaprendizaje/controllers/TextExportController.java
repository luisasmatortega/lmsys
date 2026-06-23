package com.taller.gestionaprendizaje.controllers;


import com.taller.gestionaprendizaje.utils.WordDocumentSkeletonGenerator;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/test-export")
@AllArgsConstructor
public class TextExportController {

    @GetMapping("/skeleton")
    public ResponseEntity<byte[]> testSkeletonDownload(){
        try {
            byte[] docxContent = WordDocumentSkeletonGenerator.generateTemplate();

            String filename = "Skeleton_Lesson_Plan_Template.docx";

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(
                            MediaType.parseMediaType(
                                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                            )
                    )
                    .body(docxContent);
        } catch (IOException e){
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }
}
