package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.EvaluationInstrumentCreateResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.LPEvaluationInstrumentCreateResponseDTO;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.*;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.*;

import java.util.List;

public class EvaluationInstrumentTableBuilder {
    private static final long TABLE_WIDTH = 10915;

    private static final long[] COLUMN_WIDTHS = {
            1010, 2399, 347, 2201, 319, 1944, 376, 1888, 431
    };

    private EvaluationInstrumentTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                2,
                9,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        List<EvaluationInstrumentCreateResponseDTO> activeInstruments = dto.evaluationInstrumentNames();
        List<LPEvaluationInstrumentCreateResponseDTO> selectedInstruments = dto.selectedEvalInstruments();

        buildFirstRow(table.getRow(0), activeInstruments, selectedInstruments);
        buildSecondRow(table.getRow(1), activeInstruments, selectedInstruments);
    }

    private static void buildFirstRow(
            XWPFTableRow row,
            List<EvaluationInstrumentCreateResponseDTO> activeInstruments,
            List<LPEvaluationInstrumentCreateResponseDTO> selectedInstruments
    ) {
        row.setHeight(255);

        writeCell(row.getCell(0), "INSTR. DE EVA.", WordColours.BLUE, WordColours.WHITE, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.RESTART);

        writeCell(row.getCell(1), "Lista de cotejo", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(2), checkInstrument(selectedInstruments, "Lista de cotejo"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);

        writeCell(row.getCell(3), "Escala valorativa", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(4), checkInstrument(selectedInstruments, "Escala valorativa"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);

        writeCell(row.getCell(5), "Rúbrica", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(6), checkInstrument(selectedInstruments, "Rúbrica"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);

        writeCell(row.getCell(7), "Portafolio o cuaderno", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(8), checkInstrument(selectedInstruments, "Portafolio o cuaderno"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);
    }

    private static void buildSecondRow(
            XWPFTableRow row,
            List<EvaluationInstrumentCreateResponseDTO> activeInstruments,
            List<LPEvaluationInstrumentCreateResponseDTO> selectedInstruments
    ) {
        row.setHeight(255);

        writeCell(row.getCell(0), "", WordColours.BLUE, WordColours.WHITE, false, false, 9, ParagraphAlignment.RIGHT, VerticalMergeType.CONTINUE);

        writeCell(row.getCell(1), "Ficha de observación", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(2), checkInstrument(selectedInstruments, "Ficha de observación"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);

        writeCell(row.getCell(3), "Ficha de autoevaluación", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(4), checkInstrument(selectedInstruments, "Ficha de autoevaluación"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);

        writeCell(row.getCell(5), "Registro anecdótico", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(6), checkInstrument(selectedInstruments, "Registro anecdótico"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);

        writeCell(row.getCell(7), "Cuestionario", null, WordColours.BLACK, false, true, 9, ParagraphAlignment.RIGHT, VerticalMergeType.NONE);
        writeCell(row.getCell(8), checkInstrument(selectedInstruments, "Cuestionario"), null, WordColours.BLACK, true, false, 10, ParagraphAlignment.CENTER, VerticalMergeType.NONE);
    }

    private static String checkInstrument(
            List<LPEvaluationInstrumentCreateResponseDTO> selectedInstruments,
            String instrumentName) {

        if (selectedInstruments == null) {
            return "";
        }

        // Directly look for the matching instrument name and verify its selection status
        boolean isMarked = selectedInstruments.stream()
                .anyMatch(selection -> instrumentName.equalsIgnoreCase(selection.name())
                        && selection.selected() != null
                        && selection.selected());

        return isMarked ? "X" : "";
    }

    private static void writeCell(
            XWPFTableCell cell,
            String text,
            String backgroundColor,
            String textColor,
            boolean bold,
            boolean italic,
            int fontSize,
            ParagraphAlignment alignment,
            VerticalMergeType verticalMerge
    ) {
        WordCellStyleBuilder builder = WordCellStyleBuilder.create()
                .backgroundColor(backgroundColor)
                .textColor(textColor)
                .fontSize(fontSize)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(alignment)
                .verticalMerge(verticalMerge);

        if (bold) {
            builder.bold();
        }

        if (italic) {
            builder.italic();
        }

        WordCellStyle style = builder.build();

        WordCellUtil.writeCell(cell, text, style);
    }
}
