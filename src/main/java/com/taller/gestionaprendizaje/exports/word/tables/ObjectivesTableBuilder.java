package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.ApproachCreateResponseDTO;
import com.taller.gestionaprendizaje.enums.CompetenceType;
import com.taller.gestionaprendizaje.exports.word.dto.BaseCompetencesExportDTO;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.*;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.*;

import java.util.Collections;
import java.util.List;

public class ObjectivesTableBuilder {
    private static final long TABLE_WIDTH = 10920;

    private static final long[] COLUMN_WIDTHS = {
            993, 1847, 426, 1701, 425, 567, 1417, 3544
    };

    private ObjectivesTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO lessonPlanExportDTO) {
        List<BaseCompetencesExportDTO> areaCompetences = lessonPlanExportDTO.baseCompetencesExportDTOS() != null ?
                lessonPlanExportDTO.baseCompetencesExportDTOS().stream()
                        .filter(comp -> CompetenceType.DEL_AREA == comp.competenceType())
                        .toList() : Collections.emptyList();

        List<BaseCompetencesExportDTO> transversalCompetences = lessonPlanExportDTO.baseCompetencesExportDTOS() != null ?
                lessonPlanExportDTO.baseCompetencesExportDTOS().stream()
                        .filter(comp -> CompetenceType.TRANSVERSAL == comp.competenceType())
                        .toList() : Collections.emptyList();

        int contentRowCount = Math.max(
                3, Math.max(areaCompetences.size(), transversalCompetences.size())
        );
        int totalRowsNeeded = 2 + contentRowCount;


        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                totalRowsNeeded,
                8,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        buildTitleRow(table.getRow(0));
        buildHeaderRow(table.getRow(1), lessonPlanExportDTO);
        buildDynamicContentRows(table, contentRowCount, areaCompetences, transversalCompetences, lessonPlanExportDTO);
    }

    private static void buildTitleRow(XWPFTableRow row) {
        row.setHeight(283);

        writeCell(
                row.getCell(0), "II. PROPÓSITOS", WordColours.SECTION_BLUE, WordColours.BLACK,
                true,false, false,12,8, VerticalMergeType.NONE,
                TextDirectionType.NORMAL, ParagraphAlignment.LEFT, WordFonts.TIMES_NEW_ROMAN
        );
        removeCells(row, 7, 1);
    }

    private static void buildHeaderRow(XWPFTableRow row, LessonPlanExportDTO dto) {
        row.setHeight(283);

        writeCell(
                row.getCell(0),"",
                WordColours.BLUE, WordColours.WHITE, false, false,
                false, 9, 1, VerticalMergeType.NONE,
                TextDirectionType.NORMAL, ParagraphAlignment.RIGHT, WordFonts.TIMES_NEW_ROMAN
        );

        writeCell(
                row.getCell(1), "DEL ÁREA", WordColours.WHITE, WordColours.BLACK, true,
                false, false, 8, 2, VerticalMergeType.NONE,
                TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN
        );

        writeCell(
                row.getCell(2),
                "",
                WordColours.WHITE,
                WordColours.BLACK,
                false,
                false,
                false,
                8,
                1,
                VerticalMergeType.NONE,
                TextDirectionType.NORMAL,
                ParagraphAlignment.DISTRIBUTE,
                WordFonts.TIMES_NEW_ROMAN
        );

        writeCell(
                row.getCell(3),
                "TRANSVERSAL",
                WordColours.WHITE,
                WordColours.BLACK,
                true,
                false,
                false,
                8,
                2,
                VerticalMergeType.NONE,
                TextDirectionType.NORMAL,
                ParagraphAlignment.CENTER,
                WordFonts.TIMES_NEW_ROMAN
        );

        writeCell(
                row.getCell(4),
                "",
                WordColours.WHITE,
                WordColours.BLACK,
                false,
                false,
                false,
                8,
                1,
                VerticalMergeType.NONE,
                TextDirectionType.NORMAL,
                ParagraphAlignment.CENTER,
                WordFonts.TIMES_NEW_ROMAN
        );

        writeCell(
                row.getCell(5), "ENFOQUE", WordColours.BLUE, WordColours.WHITE,
                true, false, false, 8, 1,
                VerticalMergeType.RESTART, TextDirectionType.BOTTOM_TO_TOP, ParagraphAlignment.CENTER,
                WordFonts.TIMES_NEW_ROMAN
        );

        // Dynamic extraction of data


        List<ApproachCreateResponseDTO> approachResDTO = dto.approachResponseDTOS();
        String approachTitle = (
                approachResDTO != null && !approachResDTO.isEmpty() ? approachResDTO.getFirst().description(): ""
        );

        writeCell(
                row.getCell(6), approachTitle, WordColours.WHITE, WordColours.BLACK, true, true,
                true, 10, 1, VerticalMergeType.RESTART,
                TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN
        );

        writeCell(
                row.getCell(7), "VALORES", WordColours.BLUE, WordColours.WHITE,
                true, false, false, 8, 1,
                VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER,
                WordFonts.TIMES_NEW_ROMAN
        );

        row.removeCell(4);
        row.removeCell(2);
    }

    private static void buildDynamicContentRows(
            XWPFTable table, int totalRows, List<BaseCompetencesExportDTO> areaComps,
            List<BaseCompetencesExportDTO> transComps, LessonPlanExportDTO dto
    ){
        List<ApproachCreateResponseDTO> approachResDTO = dto.approachResponseDTOS();
        String globalApproachValues =
                (approachResDTO != null && !approachResDTO.isEmpty()) ? approachResDTO.getFirst().approachValues() : "";
        String globalObservableBehaviour =
                (approachResDTO != null && !approachResDTO.isEmpty()) ? approachResDTO.getFirst().observableBehaviour() : "";

        for (int i = 0; i < totalRows; i++) {
            XWPFTableRow row = table.getRow(2 + i);
            row.setHeight(283);

            VerticalMergeType leftHeaderMerge = (i == 0) ? VerticalMergeType.RESTART : VerticalMergeType.CONTINUE;
            String leftHeaderText = (i == 0) ? "COMPETENCIA" : "";
            writeCell(row.getCell(0), leftHeaderText, WordColours.DARK_BLUE, WordColours.WHITE,
                    true, false, false, 9, 1, leftHeaderMerge,
                    TextDirectionType.BOTTOM_TO_TOP, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

            if (i < areaComps.size()) {
                BaseCompetencesExportDTO areaComp = areaComps.get(i);

                String areaMark = (
                        areaComp.isDeveloped() != null && areaComp.isDeveloped()
                ) ? "X" : "";

                writeCell(row.getCell(1), areaComp.competenceDescription(), WordColours.WHITE, WordColours.BLUE,
                        false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
                writeCell(row.getCell(2), areaMark, WordColours.WHITE, WordColours.BLUE,
                        true, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            } else {
                writeCell(row.getCell(1), "", WordColours.WHITE, WordColours.BLUE, false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
                writeCell(row.getCell(2), "", WordColours.WHITE, WordColours.BLUE, false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            }

            if (i < transComps.size()) {
                BaseCompetencesExportDTO transComp = transComps.get(i);

                String transMark = (
                        transComp.isDeveloped() != null && transComp.isDeveloped()
                ) ? "X" : "";

                writeCell(row.getCell(3), transComp.competenceDescription(), WordColours.WHITE, WordColours.BLACK,
                        false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
                writeCell(row.getCell(4), transMark, WordColours.WHITE, WordColours.BLACK,
                        true, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            } else {
                writeCell(row.getCell(3), "", WordColours.WHITE, WordColours.BLACK, false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
                writeCell(row.getCell(4), "", WordColours.WHITE, WordColours.BLACK, false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            }

            writeCell(row.getCell(5), "", WordColours.BLUE, WordColours.WHITE, false, false, false, 8, 1, VerticalMergeType.CONTINUE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            writeCell(row.getCell(6), "", WordColours.WHITE, WordColours.BLACK, false, false, false, 8, 1, VerticalMergeType.CONTINUE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

            if (i == 0) {
                writeCell(row.getCell(7), globalApproachValues, WordColours.WHITE, WordColours.BLACK, false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            } else if (i == 1) {
                writeCell(row.getCell(7), "ACTITUD OBSERVABLE", WordColours.BLUE, WordColours.WHITE, true, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            } else {
                // If it grows past row index 2, it continues cleanly appending the observable behaviors block
                writeCell(row.getCell(7), globalObservableBehaviour, WordColours.WHITE, WordColours.PURPLE, false, false, false, 8, 1, VerticalMergeType.NONE, TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
            }
        }
    }

    private static void writeCell(
            XWPFTableCell cell,
            String text,
            String backgroundColor,
            String textColor,
            boolean bold,
            boolean italic,
            boolean underlined,
            int fontSize,
            int gridSpan,
            VerticalMergeType verticalMerge,
            TextDirectionType textDirection,
            ParagraphAlignment alignment,
            String fontFamily
    ) {
        WordCellStyleBuilder builder = WordCellStyleBuilder.create()
                .backgroundColor(backgroundColor)
                .textColor(textColor)
                .fontSize(fontSize)
                .gridSpan(gridSpan)
                .verticalMerge(verticalMerge)
                .textDirection(textDirection)
                .alignment(alignment)
                .fontFamily(fontFamily);

        if (bold) {
            builder.bold();
        }

        if (italic) {
            builder.italic();
        }

        if (underlined) {
            builder.underlined();
        }

        WordCellStyle style = builder.build();

        WordCellUtil.writeCell(cell, text, style);
    }

    private static void removeCells(XWPFTableRow row, int fromInclusive, int toInclusive) {
        for (int i = fromInclusive; i >= toInclusive; i--) {
            row.removeCell(i);
        }
    }
}
