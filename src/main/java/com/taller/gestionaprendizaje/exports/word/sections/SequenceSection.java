package com.taller.gestionaprendizaje.exports.word.sections;


import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.tables.SequenceTableBuilder;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(80)
public class SequenceSection implements WordDocumentSection{
    @Override
    public void render(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        SequenceTableBuilder.buildTable(document, lessonPlanExportDTO);
    }
}
