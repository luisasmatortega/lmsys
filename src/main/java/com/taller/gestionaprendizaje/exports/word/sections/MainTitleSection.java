package com.taller.gestionaprendizaje.exports.word.sections;


import com.taller.gestionaprendizaje.dtos.responses.LPBasicInfoCreateResponseDTO;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(10)
public class MainTitleSection implements WordDocumentSection{

    @Override
    public void render(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        XWPFParagraph titleParagraph = document.createParagraph();
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        titleParagraph.setSpacingAfter(0);

        XWPFRun titleRun = titleParagraph.createRun();

        LPBasicInfoCreateResponseDTO basicInfo = lessonPlanExportDTO.basicInfoResponseDTO();
        int lessonPlanNumber = basicInfo.lessonNumber();
        int lessonPlanUnitNumber = basicInfo.unit();
        int currentYear = 2026;

        String titleText = String.format(
                "SESIÓN N° %d - UNIDAD %d - %d",
                lessonPlanNumber,
                lessonPlanUnitNumber,
                currentYear
        );

        titleRun.setText(titleText);
        titleRun.setBold(true);
        titleRun.setFontFamily(WordFonts.TIMES_NEW_ROMAN);
        titleRun.setFontSize(11);
    }
}
