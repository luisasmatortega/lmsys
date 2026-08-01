package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.PedagogicalObservationCreateResponseDTO;
import com.taller.gestionaprendizaje.enums.ObservationType;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyle;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyleBuilder;
import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.*;

import java.util.Collections;
import java.util.List;

public class TeacherReflectionsTableBuilder {
    private static final long TABLE_WIDTH = 11052;

    private static final long[] COLUMN_WIDTHS = {
            5395, 5657
    };

    private TeacherReflectionsTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                5,
                2,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        List<PedagogicalObservationCreateResponseDTO> observations = dto.pedagogicalObservations() != null
                ? dto.pedagogicalObservations() : Collections.emptyList();

        List<PedagogicalObservationCreateResponseDTO> reflections = observations.stream()
                .filter(o -> o.observationType() == ObservationType.TEACHER_REFLECTION)
                .toList();

        buildMainHeaderRow(table.getRow(0));
        buildQuestionsRow(table.getRow(1));
        buildEmptyPlaceholdersRow(table.getRow(2), reflections);
        buildBottomQuestionRow(table.getRow(3));
        buildFinalPlaceholderRow(table.getRow(4), reflections);
    }

    private static void buildMainHeaderRow(XWPFTableRow row) {
        WordCellStyle style = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.SECTION_BLUE)
                .textColor(WordColours.BLACK)
                .bold()
                .italic()
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.LEFT)
                .gridSpan(2)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "VIII. REFLEXIONES DEL DOCENTE", style);
        row.removeCell(1);
    }

    private static void buildQuestionsRow(XWPFTableRow row) {
        WordCellStyle headerStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .bold()
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "¿Qué lograron los estudiantes?", headerStyle);
        WordCellUtil.writeCell(row.getCell(1), "¿Qué dificultades se presentaron?", headerStyle);
    }

    private static void buildEmptyPlaceholdersRow(XWPFTableRow row, List<PedagogicalObservationCreateResponseDTO> reflections) {
        XWPFTableCell leftCell = row.getCell(0);
        XWPFTableCell rightCell = row.getCell(1);

        WordCellStyle baseStyle = WordCellStyleBuilder.create().build();
        WordCellUtil.writeCell(leftCell, null, baseStyle);
        WordCellUtil.writeCell(rightCell, null, baseStyle);

        String lograronText = extractContentByLabel(reflections, "lograron");
        String dificultadesText = extractContentByLabel(reflections, "dificultades");

        writeContentToCell(leftCell, lograronText);

        writeContentToCell(rightCell, dificultadesText);
    }

    private static void buildBottomQuestionRow(XWPFTableRow row) {
        WordCellStyle headerStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .bold()
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(2)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "¿En qué aspectos podría mejorar en la siguiente sesión?", headerStyle);
        row.removeCell(1);
    }

    private static void buildFinalPlaceholderRow(XWPFTableRow row, List<PedagogicalObservationCreateResponseDTO> reflections) {
        XWPFTableCell cell = row.getCell(0);

        WordCellStyle layoutStyle = WordCellStyleBuilder.create()
                .gridSpan(2)
                .build();
        WordCellUtil.writeCell(cell, null, layoutStyle);

        String mejorarText = extractContentByLabel(reflections, "mejorar");

        writeContentToCell(cell, mejorarText);

        row.removeCell(1);
    }

    private static void writeContentToCell(XWPFTableCell cell, String text) {
        XWPFParagraph p = cell.getParagraphs().isEmpty() ? cell.addParagraph() : cell.getParagraphs().get(0);
        p.setSpacingAfter(4);
        p.setSpacingBefore(2);
        p.setAlignment(ParagraphAlignment.BOTH);
        XWPFRun r = p.createRun();
        r.setText(text);
        r.setFontFamily(WordFonts.OVERLOCK);
        r.setFontSize(9);
    }

    private static String extractContentByLabel(
            List<PedagogicalObservationCreateResponseDTO> list, String labelKeyword
    ) {
        return list.stream()
                .filter(o -> o.label() != null && o.label().toLowerCase().contains(labelKeyword.toLowerCase()))
                .map(PedagogicalObservationCreateResponseDTO::content)
                .findFirst()
                .orElse(null);
    }

    private static void addEmptyPlaceholders(XWPFTableCell cell, int count) {
        int startOffset = 0;
        if (cell.getParagraphs().size() == 1 && cell.getParagraphs().get(0).getText().isEmpty()) {
            XWPFParagraph initialPara = cell.getParagraphs().get(0);
            configurePlaceholderParagraph(initialPara);
            startOffset = 1;
        }

        for (int i = startOffset; i < count; i++) {
            XWPFParagraph p = cell.addParagraph();
            configurePlaceholderParagraph(p);
        }
    }

    private static void configurePlaceholderParagraph(XWPFParagraph p) {
        p.setSpacingAfter(0);
        p.setSpacingBefore(0);
        XWPFRun r = p.createRun();
        r.setFontFamily(WordFonts.OVERLOCK);
        r.setFontSize(9);
    }
}
