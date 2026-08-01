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
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import java.util.Collections;
import java.util.List;

public class DuaAdjustmentsTableBuilder {
    private static final long TABLE_WIDTH = 11052;

    private static final long[] COLUMN_WIDTHS = {
            3681, 3260, 4111
    };

    private static final String LABEL_COMPROMISO = "Múltiples medios de Compromiso";
    private static final String LABEL_REPRESENTACION = "Múltiples medios de Representación";
    private static final String LABEL_ACCION = "Múltiples medios de Acción y Expresión";

    private DuaAdjustmentsTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                3,
                3,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        List<PedagogicalObservationCreateResponseDTO> observations = lessonPlanExportDTO.pedagogicalObservations() != null
                ? lessonPlanExportDTO.pedagogicalObservations() : Collections.emptyList();

        // Extract the content for each DUA column by type and matching label string safely
        String compromisoText = extractDuaContent(observations, LABEL_COMPROMISO);
        String representacionText = extractDuaContent(observations, LABEL_REPRESENTACION);
        String accionText = extractDuaContent(observations, LABEL_ACCION);

        buildMainHeaderRow(table.getRow(0));
        buildSubHeaderRow(table.getRow(1));
        buildContentRow(table.getRow(2), compromisoText, representacionText, accionText);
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
                .gridSpan(3)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "VI. AJUSTES DUA APLICADOS", style);
        removeCellsBackwards(row, 2, 1);
    }

    private static void buildSubHeaderRow(XWPFTableRow row) {
        WordCellStyle headerStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .bold()
                .fontSize(10)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .build();

        WordCellUtil.writeCell(row.getCell(0), LABEL_COMPROMISO, headerStyle);
        WordCellUtil.writeCell(row.getCell(1), LABEL_REPRESENTACION, headerStyle);
        WordCellUtil.writeCell(row.getCell(2), LABEL_ACCION, headerStyle);
    }

    private static void buildContentRow(XWPFTableRow row, String compromiso, String representacion, String accion) {
        WordCellStyle contentStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.BOTH)
                .build();

        WordCellUtil.writeCell(row.getCell(0), compromiso, contentStyle);
        WordCellUtil.writeCell(row.getCell(1), representacion, contentStyle);
        WordCellUtil.writeCell(row.getCell(2), accion, contentStyle);
    }

    private static String extractDuaContent(List<PedagogicalObservationCreateResponseDTO> observations, String targetLabel) {
        return observations.stream()
                .filter(obs -> obs.observationType() == ObservationType.DUA_ADAPTATION)
                .filter(obs -> obs.label() != null && targetLabel.equalsIgnoreCase(obs.label().trim()))
                .map(PedagogicalObservationCreateResponseDTO::content)
                .findFirst()
                .orElse(""); // Fallback value if no custom text was filled for this specific block
    }

    private static void removeCellsBackwards(XWPFTableRow row, int fromInclusive, int toInclusive) {
        for (int i = fromInclusive; i >= toInclusive; i--) {
            row.removeCell(i);
        }
    }
}
