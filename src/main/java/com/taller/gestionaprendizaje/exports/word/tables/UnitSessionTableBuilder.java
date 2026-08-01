package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.LearningObjectiveCreateResponseDTO;
import com.taller.gestionaprendizaje.enums.ObjectiveType;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.TextDirectionType;
import com.taller.gestionaprendizaje.exports.word.styling.VerticalMergeType;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyleBuilder;
import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

public class UnitSessionTableBuilder {

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO){
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                3,
                3,
                10915,
                new long[]{1134, 4962, 4819}
        );

        LearningObjectiveCreateResponseDTO unitObjective = lessonPlanExportDTO.learningObjectiveResponseDTOS().stream()
                .filter(obj -> ObjectiveType.UNIT.equals(obj.learningObjectiveType()))
                .findFirst()
                .orElse(null);

        LearningObjectiveCreateResponseDTO sessionObjective = lessonPlanExportDTO.learningObjectiveResponseDTOS().stream()
                .filter(obj -> ObjectiveType.SESSION.equals(obj.learningObjectiveType()))
                .findFirst()
                .orElse(null);

        String unitTitle = unitObjective != null ? unitObjective.title() : "";
        String unitPurpose = unitObjective != null ? unitObjective.purpose() : "";

        String sessionTitle = sessionObjective != null ? sessionObjective.title() : "";
        String sessionPurpose = sessionObjective != null ? sessionObjective.purpose() : "";

        buildHeaderRow(table.getRow(0));
        buildTitleRow(table.getRow(1), unitTitle, sessionTitle);
        buildPurposeRow(table.getRow(2), unitPurpose, sessionPurpose);
    }

    private static void buildHeaderRow(XWPFTableRow row) {
        row.setHeight(227);

        WordCellUtil.writeCell(
                row.getCell(0),
                "",
                WordCellStyleBuilder.create()
                        .backgroundColor(WordColours.LIGHT_GREY)
                        .textColor(WordColours.BLACK)
                        .fontSize(8)
                        .alignment(ParagraphAlignment.CENTER)
                        .diagonalBorder()
                        .build()
        );

        WordCellUtil.writeCell(
                row.getCell(1),
                "DE LA UNIDAD",
                WordCellStyleBuilder.create()
                        .backgroundColor(WordColours.DARK_BLUE)
                        .textColor(WordColours.WHITE)
                        .bold()
                        .italic()
                        .fontSize(8)
                        .alignment(ParagraphAlignment.CENTER)
                        .build()
        );

        WordCellUtil.writeCell(
                row.getCell(2),
                "DE LA SESIÓN",
                WordCellStyleBuilder.create()
                        .backgroundColor(WordColours.DARK_BLUE)
                        .textColor(WordColours.WHITE)
                        .bold()
                        .italic()
                        .fontSize(9)
                        .alignment(ParagraphAlignment.CENTER)
                        .build()
        );
    }

    private static void buildTitleRow(XWPFTableRow row, String unitTitle, String sessionTitle) {
        row.setHeight(414);

        WordCellUtil.writeCell(
                row.getCell(0),
                "TÍTULO",
                WordCellStyleBuilder.create()
                        .backgroundColor(WordColours.BLUE)
                        .textColor(WordColours.WHITE)
                        .bold()
                        .italic()
                        .fontSize(8)
                        .alignment(ParagraphAlignment.CENTER)
                        .build()
        );

        WordCellUtil.writeCell(
                row.getCell(1),
                unitTitle,
                WordCellStyleBuilder.create()
                        .textColor(WordColours.BLACK)
                        .bold()
                        .italic()
                        .fontSize(10)
                        .alignment(ParagraphAlignment.CENTER)
                        .build()
        );

        WordCellUtil.writeCell(
                row.getCell(2),
                sessionTitle,
                WordCellStyleBuilder.create()
                        .textColor(WordColours.BLACK)
                        .bold()
                        .italic()
                        .fontSize(10)
                        .alignment(ParagraphAlignment.CENTER)
                        .build()
        );
    }

    private static void buildPurposeRow(XWPFTableRow row, String unitPurpose, String sessionPurpose) {
        row.setHeight(414);

        WordCellUtil.writeCell(
                row.getCell(0),
                "PROPÓSITO",
                WordCellStyleBuilder.create()
                        .backgroundColor(WordColours.BLUE)
                        .textColor(WordColours.WHITE)
                        .bold()
                        .italic()
                        .fontSize(8)

                        .alignment(ParagraphAlignment.CENTER)
                        .build()
        );

        WordCellUtil.writeCell(
                row.getCell(1),
                unitPurpose,
                WordCellStyleBuilder.create()
                        .textColor(WordColours.BLACK)
                        .italic()
                        .fontSize(8)
                        .verticalMerge(VerticalMergeType.NONE)
                        .textDirection(TextDirectionType.NORMAL)
                        .alignment(ParagraphAlignment.LEFT)
                        .build()
        );

        WordCellUtil.writeCell(
                row.getCell(2),
                sessionPurpose,
                WordCellStyleBuilder.create()
                        .textColor(WordColours.BLACK)
                        .italic()
                        .fontSize(9)
                        .alignment(ParagraphAlignment.LEFT)
                        .build()
        );
    }
}
