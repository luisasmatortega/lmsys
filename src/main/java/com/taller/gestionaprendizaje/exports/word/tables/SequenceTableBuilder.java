package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.TeachingSequencePartCreateResponseDTO;
import com.taller.gestionaprendizaje.enums.TeachingSequencePartType;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyle;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyleBuilder;
import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.*;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SequenceTableBuilder {
    private static final long TABLE_WIDTH = 11057;

    private static final long[] COLUMN_WIDTHS = {
            5528, 2127, 29, 3373
    };

    private SequenceTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                7,
                4,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        List<TeachingSequencePartCreateResponseDTO> sequenceParts = dto.teachingSequencePartResponseDTOS() != null ?
                dto.teachingSequencePartResponseDTOS() : Collections.emptyList();

        buildMainHeaderRow(table.getRow(0));

        int currentRowIndex = 1;

        for (TeachingSequencePartType type : TeachingSequencePartType.values()){
            List<TeachingSequencePartCreateResponseDTO> phaseItems = sequenceParts.stream()
                    .filter(p -> p.teachingSequencePartType() == type)
                    .sorted(Comparator.comparing(p -> p.sortOrder() != null ? p.sortOrder() : (short) 0))
                    .collect(Collectors.toList());

            int duration = phaseItems.isEmpty() ? getDefaultDuration(type) :
                    (phaseItems.get(0).durationMinutes() != null ? phaseItems.get(0).durationMinutes() : getDefaultDuration(type));

            buildPhaseHeaderRow(table.getRow(currentRowIndex++), type.name(), "Tiempo aproximado (" + duration + "´)");
            buildPhaseContentRow(table.getRow(currentRowIndex++), phaseItems);
        }

    }

    private static void buildMainHeaderRow(XWPFTableRow row) {
        row.setHeight(340);

        WordCellStyle style = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.SECTION_BLUE)
                .textColor(WordColours.BLACK)
                .bold()
                .fontSize(11)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.LEFT)
                .gridSpan(4)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "V. SECUENCIA DIDÁCTICA", style);
        removeCellsBackwards(row, 3, 1);
    }

    private static void buildPhaseHeaderRow(XWPFTableRow row, String title, String durationText) {
        row.setHeight(340);

        WordCellStyle leftStyle = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .bold()
                .fontSize(16)
                .fontFamily(WordFonts.ERAS_BOLD_ITC)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(3)
                .build();

        WordCellStyle rightStyle = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .fontSize(10)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(1)
                .build();

        WordCellUtil.writeCell(row.getCell(0), title, leftStyle);
        WordCellUtil.writeCell(row.getCell(1), durationText, rightStyle);
        removeCellsBackwards(row, 3, 2);
    }

    private static void buildPhaseContentRow(XWPFTableRow row, List<TeachingSequencePartCreateResponseDTO> phaseItems) {
        XWPFTableCell cell = row.getCell(0);

        WordCellStyle baseStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .gridSpan(4)
                .build();
        WordCellUtil.writeCell(cell, null, baseStyle);

        if (phaseItems.isEmpty()) {
            addSequenceParagraph(cell, "No hay actividades registradas para este momento.", 11, false);
        } else {
            for (TeachingSequencePartCreateResponseDTO item : phaseItems) {
                if (item.teachingSequenceContent() != null && !item.teachingSequenceContent().isBlank()) {
                    addSequenceParagraph(cell, item.teachingSequenceContent(), 11, false);
                }
            }
        }

        removeCellsBackwards(row, 3, 1);
    }

    private static void addSequenceParagraph(XWPFTableCell cell, String text, int size, boolean isBold) {
        XWPFParagraph p = (cell.getParagraphs().size() == 1 && cell.getParagraphs().get(0).getText().isEmpty())
                ? cell.getParagraphs().get(0)
                : cell.addParagraph();

        p.setSpacingBefore(0);
        p.setSpacingAfter(5);
        p.setAlignment(ParagraphAlignment.BOTH);

        if (text != null && !text.isEmpty()) {
            XWPFRun r = p.createRun();
            r.setText(text);
            r.setFontSize(size);
            r.setBold(isBold);
            r.setFontFamily(WordFonts.OVERLOCK);
        }
    }

    private static int getDefaultDuration(TeachingSequencePartType type) {
        return switch (type) {
            case INICIO -> 10;
            case DESARROLLO -> 30;
            case CIERRE -> 5;
            default -> 0;
        };
    }

    private static void removeCellsBackwards(XWPFTableRow row, int fromInclusive, int toInclusive) {
        for (int i = fromInclusive; i >= toInclusive; i--) {
            row.removeCell(i);
        }
    }
}
