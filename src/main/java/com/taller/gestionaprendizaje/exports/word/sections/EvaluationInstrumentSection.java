package com.taller.gestionaprendizaje.exports.word.sections;

import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.tables.EvaluationInstrumentTableBuilder;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(60)
public class EvaluationInstrumentSection implements WordDocumentSection{
    @Override
    public void render(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        EvaluationInstrumentTableBuilder.buildTable(document, lessonPlanExportDTO);
    }

}
