package com.taller.gestionaprendizaje.exports.word.controller;


import com.taller.gestionaprendizaje.exports.word.services.WordDocumentGenerator;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/export")
@AllArgsConstructor
public class WordExportController {

    private final WordDocumentGenerator wordDocumentGenerator;

    @GetMapping("/lesson-plan/{id}")
    public ResponseEntity<byte[]> testDownload(@PathVariable Long id){
        byte[] docxContent = wordDocumentGenerator.generateTemplate(id);

        String filename = "lesson-plan-" + id + ".docx";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                ))
                .body(docxContent);
    }
}
