package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.LPPreparationDetailCreateResponseDTO;
import com.taller.gestionaprendizaje.enums.PreparationDetailType;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.*;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PreparationTableBuilder {

    private static final long TABLE_WIDTH = 11070;

    private static final long[] COLUMN_WIDTHS = {
            5665, 1560, 425, 1417, 426, 1134, 443
    };

    private PreparationTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                7,
                7,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );


        List<String> activeMaterials = dto.preparationExportDTO().activeMaterialNames() != null
                ? dto.preparationExportDTO().activeMaterialNames() : Collections.emptyList();

        List<LPPreparationDetailCreateResponseDTO> details = dto.preparationExportDTO().preparationDetails() != null
                ? dto.preparationExportDTO().preparationDetails() : Collections.emptyList();

        List<String> tasks = details.stream()
                .filter(d -> d.preparationDetailType() == PreparationDetailType.PRE_SESSION_TASK)
                .map(LPPreparationDetailCreateResponseDTO::content)
                .collect(Collectors.toList());

        List<String> links = details.stream()
                .filter(d -> d.preparationDetailType() == PreparationDetailType.REFERENCE)
                .map(LPPreparationDetailCreateResponseDTO::content)
                .collect(Collectors.toList());

        buildMainHeaderRow(table.getRow(0));
        buildSubHeaderRow(table.getRow(1));
        buildFirstContentRow(table.getRow(2), tasks, activeMaterials);
        buildMaterialRow(table.getRow(3), new String[]{"Colchonetas", "Conos", "Cronómetro"}, activeMaterials);
        buildMaterialRow(table.getRow(4), new String[]{"Platillos", "Tiza", "Palos"}, activeMaterials);
        buildBibliographyHeaderRow(table.getRow(5), new String[]{"Net", "Antifaz", "Raquetas"}, activeMaterials);
        buildHyperlinkAndFinalMaterialsRow(table.getRow(6), links, new String[]{"Medicin ball", "Cartones", "Papelote"}, activeMaterials);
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
                .gridSpan(7)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "IV. PREPARACIÓN DE LA SESIÓN DE APRENDIZAJE:", style);
        removeCellsBackwards(row, 6, 1);
    }


    private static void buildSubHeaderRow(XWPFTableRow row) {
        row.setHeight(227);

        WordCellStyle leftHeaderStyle = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .fontSize(11)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(1)
                .build();

        WordCellStyle rightHeaderStyle = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .fontSize(11)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(6)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "¿Qué necesitamos hacer antes de la sesión?", leftHeaderStyle);
        WordCellUtil.writeCell(row.getCell(1), "¿Qué recursos o materiales se utilizarán?", rightHeaderStyle);
        removeCellsBackwards(row, 6, 2);
    }

    private static void buildFirstContentRow(XWPFTableRow row, List<String> tasks, List<String> activeMaterials) {
        row.setHeight(252);

        XWPFTableCell listCell = row.getCell(0);
        WordCellStyle listStyle = WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .fontSize(9)
                .fontFamily(WordFonts.TIMES_NEW_ROMAN)
                .alignment(ParagraphAlignment.BOTH)
                .verticalMerge(VerticalMergeType.RESTART)
                .build();

        // Write base element setup to clear standard paragraphs safely
        WordCellUtil.writeCell(listCell, null, listStyle);

        if (tasks.isEmpty()) {
            addCustomBullet(listCell, "Organizar el espacio en el patio que van a necesitar.");
        } else {
            for (String task : tasks) {
                addCustomBullet(listCell, task);
            }
        }

        String[] labels = {"Cuerdas", "Balones", "Pelotas"};
        populateMaterialCells(row, labels, activeMaterials);
    }

    private static void buildMaterialRow(XWPFTableRow row, String[] labels, List<String> activeMaterials) {
        row.setHeight(252);

        WordCellStyle mergeStyle = WordCellStyleBuilder.create()
                .verticalMerge(VerticalMergeType.CONTINUE)
                .build();
        WordCellUtil.writeCell(row.getCell(0), null, mergeStyle);

        populateMaterialCells(row, labels, activeMaterials);
    }

    private static void buildBibliographyHeaderRow(XWPFTableRow row, String[] labels, List<String> activeMaterials) {
        row.setHeight(252);

        WordCellStyle headerStyle = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .build();

        WordCellUtil.writeCell(row.getCell(0), "Consulta bibliográfica, enlace Web, otros", headerStyle);

        populateMaterialCells(row, labels, activeMaterials);
    }

    private static void buildHyperlinkAndFinalMaterialsRow(
            XWPFTableRow row, List<String> links, String[] labels, List<String> activeMaterials
    ) {
        row.setHeight(252);

        XWPFTableCell linkCell = row.getCell(0);
        WordCellStyle baseCellLayout = WordCellStyleBuilder.create()
                .alignment(ParagraphAlignment.CENTER)
                .build();
        WordCellUtil.writeCell(linkCell, null, baseCellLayout);

        if (links == null || links.isEmpty()) {
            WordCellUtil.writeCell(linkCell, "---", centeredValueStyle());
        } else {
            // Dynamically append each link on a new line inside the cell
            for (int i = 0; i < links.size(); i++) {
                appendCellLinkLine(linkCell, links.get(i), i > 0);
            }
        }

        populateMaterialCells(row, labels, activeMaterials);
    }

    private static void populateMaterialCells(XWPFTableRow row, String[] labels, List<String> activeMaterials) {
        int cellIndex = 1;
        for (String label : labels) {
            String checkMark = activeMaterials.stream().anyMatch(label::equalsIgnoreCase) ? "X" : "";

            WordCellUtil.writeCell(row.getCell(cellIndex++), label, centeredValueStyle());
            WordCellUtil.writeCell(row.getCell(cellIndex++), checkMark, centeredValueStyle());
        }
    }

    private static WordCellStyle centeredValueStyle() {
        return WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .fontSize(9)
                .fontFamily(WordFonts.OVERLOCK)
                .alignment(ParagraphAlignment.CENTER)
                .build();
    }

    private static void addCustomBullet(XWPFTableCell cell, String text) {
        XWPFParagraph p = (cell.getParagraphs().size() == 1 && cell.getParagraphs().get(0).getText().isEmpty())
                ? cell.getParagraphs().get(0)
                : cell.addParagraph();

        p.setSpacingBefore(0);
        p.setSpacingAfter(0);
        p.setAlignment(ParagraphAlignment.BOTH);

        XWPFRun run = p.createRun();
        run.setText("• " + text);
        run.setFontFamily(WordFonts.TIMES_NEW_ROMAN);
        run.setFontSize(9);
    }

    private static void appendCellLinkLine(XWPFTableCell cell, String content, boolean addNewParagraph) {
        XWPFParagraph p = addNewParagraph ? cell.addParagraph() : cell.getParagraphs().get(0);
        p.setSpacingBefore(0);
        p.setSpacingAfter(0);
        p.setAlignment(ParagraphAlignment.CENTER);

        XWPFRun run = p.createRun();
        run.setText(content);
        run.setFontSize(8);

        if (content != null && (content.startsWith("http://") || content.startsWith("https://"))) {
            run.setUnderline(UnderlinePatterns.SINGLE);
            run.setColor(WordColours.HYPERLINK_BLUE);
            run.setFontFamily(WordFonts.ARIAL);
        } else {
            run.setFontFamily(WordFonts.OVERLOCK);
        }
    }

    private static void removeCellsBackwards(XWPFTableRow row, int fromInclusive, int toInclusive) {
        for (int i = fromInclusive; i >= toInclusive; i--) {
            row.removeCell(i);
        }
    }
}
