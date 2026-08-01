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

public class SpecificNeedsTableBuilder {
    private static final long TABLE_WIDTH = 11052;

    private static final long[] COLUMN_WIDTHS = {
            5665, 5387
    };

    private SpecificNeedsTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                3,
                2,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        List<PedagogicalObservationCreateResponseDTO> observations = dto.pedagogicalObservations() != null
                ? dto.pedagogicalObservations() : Collections.emptyList();

        List<PedagogicalObservationCreateResponseDTO> specialNeeds = observations.stream()
                .filter(o -> o.observationType() == ObservationType.SPECIAL_NEEDS)
                .toList();

        buildMainHeaderRow(table.getRow(0));
        buildSubHeaderRow(table.getRow(1));
        buildContentRow(table.getRow(2), specialNeeds);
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

        WordCellUtil.writeCell(row.getCell(0), "VII. AJUSTES PARA NECESIDADES ESPECÍFICAS", style);
        row.removeCell(1);
    }

    private static void buildSubHeaderRow(XWPFTableRow row) {
        WordCellStyle headerStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .bold()
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "Para Estudiantes con TDAH", headerStyle);
        WordCellUtil.writeCell(row.getCell(1), "Para Estudiantes con TEA", headerStyle);
    }

    private static void buildContentRow(XWPFTableRow row, List<PedagogicalObservationCreateResponseDTO> specialNeeds) {
        WordCellStyle contentStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.BOTH)
                .build();

        String tdahText = extractContentByLabel(specialNeeds, "TDAH");
        String teaText = extractContentByLabel(specialNeeds, "TEA");

        WordCellUtil.writeCell(row.getCell(0), tdahText, contentStyle);
        WordCellUtil.writeCell(row.getCell(1), teaText, contentStyle);
    }

    private static String extractContentByLabel(List<PedagogicalObservationCreateResponseDTO> list, String labelKeyword) {
        return list.stream()
                .filter(o -> o.label() != null && o.label().toLowerCase().contains(labelKeyword.toLowerCase()))
                .map(PedagogicalObservationCreateResponseDTO::content)
                .findFirst()
                .orElse("---");
    }
}
