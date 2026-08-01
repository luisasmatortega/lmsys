package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.exports.word.dto.EvaluationCompetenceDTO;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.*;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordRunUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.*;

import java.util.ArrayList;
import java.util.List;

public class EvaluationTableBuilder {
    private static final long TABLE_WIDTH = 10915;

    private static final long[] COLUMN_WIDTHS = {
            1010, 1624, 1194, 1996, 1276, 2168, 1647
    };

    private static final long TOTAL_TABLE_WIDTH = 10915;
    private static final long HEADER_COLUMN_WIDTH = 1010;

    private EvaluationTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        List<EvaluationCompetenceDTO> evalCompsDTOS = dto.evaluationCompetenceDTOS();

        if (evalCompsDTOS == null || evalCompsDTOS.isEmpty()) {
            return; // Nothing to render
        }

        int totalDataColumns = 0;
        for (EvaluationCompetenceDTO comp : evalCompsDTOS) {
            totalDataColumns += Math.max(1, comp.dynamicSkills().size());
        }
        int totalColumns = 1 + totalDataColumns; // +1 for row headers column

        // 2. Distribute cell widths dynamically across Apache POI columns
        long[] columnWidths = new long[totalColumns];
        columnWidths[0] = HEADER_COLUMN_WIDTH;
        long remainingWidth = TOTAL_TABLE_WIDTH - HEADER_COLUMN_WIDTH;
        long perCellWidth = remainingWidth / totalDataColumns;
        for (int i = 1; i < totalColumns; i++) {
            columnWidths[i] = perCellWidth;
        }

        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,6,totalColumns, TOTAL_TABLE_WIDTH, columnWidths
        );

        // 3. Build rows dynamically using grid spans
        buildTitleRow(table.getRow(0), totalColumns);
        buildCompetenceRow(table.getRow(1), evalCompsDTOS);
        buildCapacityRow(table.getRow(2), evalCompsDTOS);
        buildStandardsRow(table.getRow(3), evalCompsDTOS);
        buildEvaluationCriteriaRow(table.getRow(4), evalCompsDTOS);
        buildEvidenceRow(table.getRow(5), evalCompsDTOS);
    }

    private static void buildTitleRow(XWPFTableRow row, int totalColumns) {
        row.setHeight(397);

        writeCell(row.getCell(0), "III. EVALUACIÓN ", WordColours.SECTION_BLUE, WordColours.BLACK,
                true, false, 11, totalColumns, TextDirectionType.NORMAL, ParagraphAlignment.LEFT,
                WordFonts.TIMES_NEW_ROMAN);

        removeRedundantCells(row, 1);
    }

    private static void buildCompetenceRow(XWPFTableRow row, List<EvaluationCompetenceDTO> comps) {
        writeCell(
                row.getCell(0), "COMP.", WordColours.DARK_BLUE, WordColours.WHITE,
                false, false, 9, 1, TextDirectionType.NORMAL,
                ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

        int currentCellIndex = 1;
        List<Integer> cellsToRemove = new ArrayList<>();

        for (int i = 0; i < comps.size(); i++){
            EvaluationCompetenceDTO comp = comps.get(i);

            int span = skillCount(comp);

            String text = comp.competenceDescription() != null && !comp.competenceDescription().isBlank()
                    ? comp.competenceDescription() : "--------------";

            writeCell(
                    row.getCell(currentCellIndex),
                    text,
                    null,
                    WordColours.BLACK,
                    false,
                    false,
                    9,
                    span,
                    TextDirectionType.NORMAL,
                    ParagraphAlignment.CENTER,
                    WordFonts.TIMES_NEW_ROMAN
            );

            markCoveredCellsForRemoval(cellsToRemove, currentCellIndex, span);

            currentCellIndex += span;
        }

        removeCellsByIndex(row, cellsToRemove);
    }

    private static void buildCapacityRow(XWPFTableRow row, List<EvaluationCompetenceDTO> comps) {
        writeCell(row.getCell(0), "CAP.", WordColours.DARK_BLUE, WordColours.WHITE,
                false, false, 9, 1, TextDirectionType.NORMAL,
                ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

        int currentCellIndex = 1;

        for (EvaluationCompetenceDTO comp : comps){
            if (comp.dynamicSkills() == null || comp.dynamicSkills().isEmpty()){
                writeCell(row.getCell(currentCellIndex++), "-------------", null,
                        WordColours.BLACK, false, false, 6, 1,
                        TextDirectionType.NORMAL, ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN
                );
            } else{
                for (String skill : comp.dynamicSkills()) {
                    String skillText = (skill != null && !skill.isBlank()) ? skill : "-------------";

                    writeCell(row.getCell(currentCellIndex++), skillText, null, WordColours.BLACK,
                            false, true, 6, 1, TextDirectionType.NORMAL,
                            ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);
                }
            }
        }
        removeRedundantCells(row, currentCellIndex);
    }

    private static void buildStandardsRow(XWPFTableRow row, List<EvaluationCompetenceDTO> comps) {
        row.setHeight(1134);

        writeCell(
                row.getCell(0), "ESTÁNDARES", WordColours.DARK_BLUE, WordColours.WHITE,
                false, false, 8, 1, TextDirectionType.BOTTOM_TO_TOP,
                ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN
        );

        int currentCellIndex = 1;
        List<Integer> cellsToRemove = new ArrayList<>();

        for (EvaluationCompetenceDTO comp : comps) {
            int span = skillCount(comp);

            String standardsText = (comp.learningStandards() != null && !comp.learningStandards().isEmpty())
                    ? String.join("\n", comp.learningStandards())
                    : "-------------";

            writeCell(row.getCell(currentCellIndex), standardsText, null, WordColours.BLACK,
                    false, false, 8, span, TextDirectionType.NORMAL,
                    ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

            markCoveredCellsForRemoval(cellsToRemove, currentCellIndex, span);

            currentCellIndex += span;
        }

        removeCellsByIndex(row, cellsToRemove);
    }

    private static void buildEvaluationCriteriaRow(XWPFTableRow row, List<EvaluationCompetenceDTO> comps) {
        writeCell(row.getCell(0), "CRIT. EVA.", WordColours.DARK_BLUE, WordColours.WHITE,
                false, false, 9, 1, TextDirectionType.NORMAL,
                ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

        int currentCellIndex = 1;
        List<Integer> cellsToRemove = new ArrayList<>();

        for (EvaluationCompetenceDTO comp : comps) {
            int span = skillCount(comp);

            String criteriaText = (comp.evaluationCriterion() != null && !comp.evaluationCriterion().isEmpty())
                    ? String.join("\n", comp.evaluationCriterion())
                    : "-------------";

            writeCell(row.getCell(currentCellIndex), criteriaText, null, WordColours.BLACK,
                    false, false, 9, span, TextDirectionType.NORMAL,
                    ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN
            );

            markCoveredCellsForRemoval(cellsToRemove, currentCellIndex, span);

            currentCellIndex += span;
        }

        removeCellsByIndex(row, cellsToRemove);
    }

    private static void buildEvidenceRow(XWPFTableRow row, List<EvaluationCompetenceDTO> comps) {
        row.setHeight(510);

        writeCell(row.getCell(0), "EVIDENCIA", WordColours.DARK_BLUE, WordColours.WHITE,
                false, true, 9, 1, TextDirectionType.NORMAL,
                ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

        int currentCellIndex = 1;
        List<Integer> cellsToRemove = new ArrayList<>();

        for (EvaluationCompetenceDTO comp : comps) {
            int span = skillCount(comp);

            String evidenceText = (comp.evidence() != null && !comp.evidence().isBlank())
                    ? comp.evidence() : "-------------";

            writeCell(row.getCell(currentCellIndex), evidenceText, null, WordColours.BLACK,
                    false, false, 8, span, TextDirectionType.NORMAL,
                    ParagraphAlignment.CENTER, WordFonts.TIMES_NEW_ROMAN);

            markCoveredCellsForRemoval(cellsToRemove, currentCellIndex, span);

            currentCellIndex += span;
        }

        removeCellsByIndex(row, cellsToRemove);
    }

    private static void removeRedundantCells(XWPFTableRow row, int keepUpTo) {
        for (int i = row.getTableCells().size() - 1; i >= keepUpTo; i--) {
            row.removeCell(i);
        }
    }

    private static void writeCell(
            XWPFTableCell cell,
            String text,
            String backgroundColor,
            String textColor,
            boolean bold,
            boolean italic,
            int fontSize,
            int gridSpan,
            TextDirectionType textDirection,
            ParagraphAlignment alignment,
            String fontFamily
    ) {
        WordCellStyleBuilder builder = WordCellStyleBuilder.create()
                .backgroundColor(backgroundColor)
                .textColor(textColor)
                .fontSize(fontSize)
                .gridSpan(gridSpan)
                .textDirection(textDirection)
                .alignment(alignment)
                .fontFamily(fontFamily);

        if (bold) {
            builder.bold();
        }

        if (italic) {
            builder.italic();
        }

        WordCellStyle style = builder.build();

        WordCellUtil.writeCell(cell, text, style);
    }

    private static int skillCount(EvaluationCompetenceDTO compDTO){
        if (compDTO.dynamicSkills() == null || compDTO.dynamicSkills().isEmpty()){
            return 1;
        }

        return compDTO.dynamicSkills().size();
    }

    private static void markCoveredCellsForRemoval(
            List<Integer> cellsToRemove, int startCellIndex, int span
    ){
        if (span <= 1) {
            return;
        }

        for (int i = startCellIndex + 1; i < startCellIndex + span; i++){
            cellsToRemove.add(i);
        }
    }

    private static void removeCellsByIndex (XWPFTableRow row, List<Integer> indexesToRemove){
        indexesToRemove.stream()
                .distinct()
                .sorted((a,b) -> Integer.compare(b, a))
                .forEach(row::removeCell);
    }

    private static void fillHighlightedStandards(
            XWPFParagraph vidaSaludableParagraph,
            XWPFParagraph socioMotricesParagraph
    ) {
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, "Asume una vida saludable cuando ", WordColours.HIGHLIGHT_GREEN, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, "evalúa sus necesidades calóricas y toma en cuenta su gasto calórico diario, los alimentos que consume, su origen e inocuidad, y las características de la actividad física que practica", WordColours.HIGHLIGHT_YELLOW, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, ". ", null, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, "Elabora un programa de actividad física y alimentación saludable", WordColours.HIGHLIGHT_ROSE, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, ", ", null, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, "interpretando los resultados de las pruebas de aptitud física, entre otras, para mantener y/o mejorar su bienestar", WordColours.HIGHLIGHT_GREEN, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, ". ", null, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, "Participa regularmente en sesiones de actividad física de diferente intensidad", WordColours.HIGHLIGHT_LIGHT_BLUE, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, " y pr", null, WordFonts.ARIAL, 8);
        WordRunUtil.addHighlightedRun(vidaSaludableParagraph, "omueve campañas donde se promocione la salud integrada al bienestar colectivo.", WordColours.HIGHLIGHT_BEIGE, WordFonts.ARIAL, 8);

        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "Interactúa a través de sus habilidades sociomotrices ", null, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "integrando a todas las personas de la comunidad educativa en eventos lúdico-deportivos", WordColours.HIGHLIGHT_RED, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, " y ", null, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "promoviendo la práctica de actividad física basada en el disfrute, la tolerancia, equidad de género, inclusión y respeto", WordColours.HIGHLIGHT_ORANGE, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, ", ", null, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "asumiendo su responsabilidad durante todo el proceso.", WordColours.HIGHLIGHT_YELLOW, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, " ", null, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "Propone sistemas tácticos de juego en la resolución de problemas", WordColours.HIGHLIGHT_GREEN, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, " y ", null, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "los adecúa según las necesidades del entorno, ", WordColours.HIGHLIGHT_PINK, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, "asumiendo y adjudicando roles y funciones bajo un sistema de juego que vincula las habilidades y capacidades de cada uno de los integrantes del equipo", WordColours.HIGHLIGHT_LIGHT_BLUE, WordFonts.OVERLOCK, 8);
        WordRunUtil.addHighlightedRun(socioMotricesParagraph, " en la práctica de diferentes actividades físicas.", null, WordFonts.OVERLOCK, 8);
    }

}