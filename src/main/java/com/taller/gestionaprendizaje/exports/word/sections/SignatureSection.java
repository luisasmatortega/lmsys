package com.taller.gestionaprendizaje.exports.word.sections;


import com.taller.gestionaprendizaje.dtos.responses.SchoolContextCreateResponseDTO;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.support.WordSpacingUtil;
import com.taller.gestionaprendizaje.exports.word.tables.SignatureBuilder;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(120)
public class SignatureSection implements WordDocumentSection{
    @Override
    public void render(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        WordSpacingUtil.addSmallSpace(document);
        WordSpacingUtil.addSmallSpace(document);

        SchoolContextCreateResponseDTO context = (lessonPlanExportDTO != null)
                ? lessonPlanExportDTO.schoolContextResponseDTO() : null;

        String teacherName = (context != null && context.teacher() != null)
                ? context.teacher()
                : "Docente de Aula";

        String headteacherName = (context != null && context.headteacher() != null)
                ? context.headteacher()
                : "Dirección";

        SignatureBuilder.buildSignatures(document, teacherName);
    }
}
