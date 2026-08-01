package com.taller.gestionaprendizaje.exports.word.sections;

import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

public interface WordDocumentSection {
    void render(XWPFDocument document, LessonPlanExportDTO data);
}
