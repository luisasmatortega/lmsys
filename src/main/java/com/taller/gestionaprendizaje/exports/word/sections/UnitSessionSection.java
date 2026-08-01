package com.taller.gestionaprendizaje.exports.word.sections;

import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.tables.UnitSessionTableBuilder;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(40)
public class UnitSessionSection implements WordDocumentSection {
    @Override
    public void render(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        UnitSessionTableBuilder.buildTable(document, lessonPlanExportDTO);
    }
}
