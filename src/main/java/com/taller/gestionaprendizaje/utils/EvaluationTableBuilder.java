package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static com.taller.gestionaprendizaje.utils.DatosGeneralesTableBuilder.setTableBorders;

public class EvaluationTableBuilder {

    public static void buildTable(XWPFDocument document){
        XWPFTable table = document.createTable(6, 7);

        // --- LOCK THE WIDTHS (Fixed Layout) ---
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) {
            tblPr = table.getCTTbl().addNewTblPr();
        }

        // 1. Set the exact total width (10915 dxa)
        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(10915));
        tblW.setType(STTblWidth.DXA);

        // 2. Lock layout to FIXED
        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        // --- SETUP GRID COLUMN WIDTHS ---
        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 1010, 1624, 1194, 1996, 1276, 2168, 1647 };
        for (long individualColWidth : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(individualColWidth));
        }

// ROW 0: EVALUACIÓN Title
        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(397);
        formatCell(row0.getCell(0), "EVALUACIÓN ", "C6D9F1", "000000", true, false, 8, 7, null, ParagraphAlignment.CENTER, "Overlock");
        for (int i = 6; i >= 1; --i) { row0.removeCell(i); } // Remove spanned cells

        // ROW 1: Competencias (COMP.)
        XWPFTableRow row1 = table.getRow(1);
        formatCell(row1.getCell(0), "COMP.", "002060", "FFFFFF", false, false, 9, 1, null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row1.getCell(1), "Se desenvuelve de manera autónoma a través de su motricidad", null, "0070C0", false, false, 8, 2, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row1.getCell(3), "Asume una vida saludable.", null, "00B050", false, false, 8, 2, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row1.getCell(5), "Interactúa a través de sus habilidades socio motrices", null, "7030A0", false, false, 8, 2, null, ParagraphAlignment.CENTER, "Overlock");
        row1.removeCell(6); row1.removeCell(4); row1.removeCell(2);

        // ROW 2: Capacidades (CAP.) -> Notice the extremely tiny 5pt and 6pt font sizes per the XML!
        XWPFTableRow row2 = table.getRow(2);
        formatCell(row2.getCell(0), "CAP.", "002060", "FFFFFF", false, false, 9, 1, null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row2.getCell(1), "Comprende su cuerpo", null, "7030A0", false, false, 6, 1, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(2), "Se expresa corporalmente", null, "7030A0", false, true, 6, 1, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(3), "Comprende las relaciones entre la actividad física, alimentación, postura, higiene corporal y del ambiente y la salud.", null, "7030A0", false, true, 5, 1, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(4), "Incorpora prácticas que mejoran su calidad de vida.", null, "7030A0", false, true, 5, 1, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(5), "Se relaciona utilizando sus habilidades sociomotrices", null, "000000", false, true, 5, 1, null, ParagraphAlignment.BOTH, "Overlock");
        formatCell(row2.getCell(6), "Crea y aplica estrategias y tácticas de juego", null, "7030A0", false, true, 5, 1, null, ParagraphAlignment.CENTER, "Overlock");

        // ROW 3: Estándares (ESTÁNDARES) -> Includes Vertical text and Highlights
        XWPFTableRow row3 = table.getRow(3);
        row3.setHeight(1134);
        formatCell(row3.getCell(0), "ESTÁNDARES", "002060", "FFFFFF", false, false, 9, 1, "btLr", ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(1), "-------------", null, "000000", false, true, 8, 2, null, ParagraphAlignment.CENTER, "Arial");

        // We initialize cells 3 and 5 as empty, then manually inject the highlighted runs
        formatCell(row3.getCell(3), "", null, "000000", false, false, 8, 2, null, ParagraphAlignment.BOTH, "Arial");
        formatCell(row3.getCell(5), "", null, "000000", false, false, 8, 2, null, ParagraphAlignment.BOTH, "Overlock");

        fillHighlightedStandards(row3.getCell(3).getParagraphs().getFirst(), row3.getCell(5).getParagraphs().getFirst());
        row3.removeCell(6); row3.removeCell(4); row3.removeCell(2);

        // ROW 4: Criterios de Evaluación (CRIT. EVA.)
        XWPFTableRow row4 = table.getRow(4);
        formatCell(row4.getCell(0), "CRIT. EVA.", "002060", "FFFFFF", false, false, 9, 1, null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row4.getCell(1), "---------------", null, "0070C0", false, false, 9, 2, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(3), "Propone y ejecuta hábitos de vida saludable.", null, "00B050", false, false, 10, 2, null, ParagraphAlignment.BOTH, "Overlock");
        formatCell(row4.getCell(5), "Interactúa de manera asertiva al participar de las actividades físicas.", null, "7030A0", false, false, 9, 2, null, ParagraphAlignment.BOTH, "Overlock");
        row4.removeCell(6); row4.removeCell(4); row4.removeCell(2);

        // ROW 5: Evidencia (EVIDENCIA)
        XWPFTableRow row5 = table.getRow(5);
        row5.setHeight(510);
        formatCell(row5.getCell(0), "EVIDENCIA", "002060", "FFFFFF", false, true, 9, 1, null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row5.getCell(1), "-----------------", null, "000000", false, false, 10, 2, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row5.getCell(3), "Técnicas de relajación", null, "000000", false, false, 10, 2, null, ParagraphAlignment.BOTH, "Overlock");
        formatCell(row5.getCell(5), "Interacción asertiva", null, "000000", false, false, 10, 2, null, ParagraphAlignment.BOTH, "Overlock");
        row5.removeCell(6); row5.removeCell(4); row5.removeCell(2);

    }

    private static void fillHighlightedStandards(XWPFParagraph p3, XWPFParagraph p5) {
        // Vida Saludable Paragraph
        addHighlightedRun(p3, "Asume una vida saludable cuando ", "92D050", "Arial");
        addHighlightedRun(p3, "evalúa sus necesidades calóricas y toma en cuenta su gasto calórico diario, los alimentos que consume, su origen e inocuidad, y las características de la actividad física que practica", "FFFF00", "Arial");
        addHighlightedRun(p3, ". ", null, "Arial");
        addHighlightedRun(p3, "Elabora un programa de actividad física y alimentación saludable", "D99594", "Arial");
        addHighlightedRun(p3, ", ", null, "Arial");
        addHighlightedRun(p3, "interpretando los resultados de las pruebas de aptitud física, entre otras, para mantener y/o mejorar su bienestar", "92D050", "Arial");
        addHighlightedRun(p3, ". ", null, "Arial");
        addHighlightedRun(p3, "Participa regularmente en sesiones de actividad física de diferente intensidad", "00B0F0", "Arial");
        addHighlightedRun(p3, " y pr", null, "Arial");
        addHighlightedRun(p3, "omueve campañas donde se promocione la salud integrada al bienestar colectivo.", "DDD9C3", "Arial");

        // Habilidades Sociomotrices Paragraph
        addHighlightedRun(p5, "Interactúa a través de sus habilidades sociomotrices ", null, "Overlock");
        addHighlightedRun(p5, "integrando a todas las personas de la comunidad educativa en eventos lúdico-deportivos", "C0504D", "Overlock");
        addHighlightedRun(p5, " y ", null, "Overlock");
        addHighlightedRun(p5, "promoviendo la práctica de actividad física basada en el disfrute, la tolerancia, equidad de género, inclusión y respeto", "FABF8F", "Overlock");
        addHighlightedRun(p5, ", ", null, "Overlock");
        addHighlightedRun(p5, "asumiendo su responsabilidad durante todo el proceso.", "FFFF00", "Overlock");
        addHighlightedRun(p5, " ", null, "Overlock");
        addHighlightedRun(p5, "Propone sistemas tácticos de juego en la resolución de problemas", "92D050", "Overlock");
        addHighlightedRun(p5, " y ", null, "Overlock");
        addHighlightedRun(p5, "los adecúa según las necesidades del entorno, ", "E5B8B7", "Overlock");
        addHighlightedRun(p5, "asumiendo y adjudicando roles y funciones bajo un sistema de juego que vincula las habilidades y capacidades de cada uno de los integrantes del equipo", "00B0F0", "Overlock");
        addHighlightedRun(p5, " en la práctica de diferentes actividades físicas.", null, "Overlock");
    }

    private static void addHighlightedRun(XWPFParagraph para, String text, String highlightHex, String fontFamily) {
        XWPFRun run = para.createRun();
        run.setText(text);
        run.setFontFamily(fontFamily);
        run.setFontSize(8); // Size 16 in XML = 8pt
        run.setColor("000000");

        if (highlightHex != null && !highlightHex.isEmpty()) {
            CTRPr rPr = run.getCTR().isSetRPr() ? run.getCTR().getRPr() : run.getCTR().addNewRPr();
            CTShd shd = rPr.sizeOfShdArray() > 0
                    ? rPr.getShdArray(0)
                    : rPr.addNewShd();
            shd.setVal(STShd.CLEAR);
            shd.setColor("auto");
            shd.setFill(highlightHex);
        }
    }

    private static void formatCell(
            XWPFTableCell cell, String text, String bgColor, String textColor,
            boolean isBold, boolean isItalic, int fontSize, int gridSpan,
            String textDir, ParagraphAlignment align, String fontFamily
    ) {
        CTTcPr ctTcPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();

        // Background Color
        if (bgColor != null && !bgColor.isEmpty()) {
            CTShd ctShd = ctTcPr.isSetShd() ? ctTcPr.getShd() : ctTcPr.addNewShd();
            ctShd.setVal(STShd.CLEAR);
            ctShd.setColor("auto");
            ctShd.setFill(bgColor);
        }

        // Vertical Alignment
        CTVerticalJc verticalJc = ctTcPr.isSetVAlign() ? ctTcPr.getVAlign() : ctTcPr.addNewVAlign();
        verticalJc.setVal(STVerticalJc.CENTER);

        // Horizontal Merge (GridSpan)
        if (gridSpan > 1) {
            CTDecimalNumber ctDecimalNumber = ctTcPr.isSetGridSpan() ? ctTcPr.getGridSpan() : ctTcPr.addNewGridSpan();
            ctDecimalNumber.setVal(BigInteger.valueOf(gridSpan));
        }

        // Text Direction (Vertical Text)
        if (textDir != null) {
            CTTextDirection ctTextDirection = ctTcPr.isSetTextDirection() ? ctTcPr.getTextDirection() : ctTcPr.addNewTextDirection();
            if (textDir.equalsIgnoreCase("btLr")) {
                ctTextDirection.setVal(STTextDirection.BT_LR);
            }
        }

        XWPFParagraph paragraph = cell.getParagraphs().getFirst();
        if (paragraph == null) { paragraph = cell.addParagraph(); }
        if (align != null) { paragraph.setAlignment(align); }
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        if (text != null && !text.isEmpty()) {
            XWPFRun run = paragraph.createRun();
            run.setText(text);
            if (textColor != null && !textColor.isEmpty()) run.setColor(textColor);
            run.setBold(isBold);
            run.setItalic(isItalic);
            if (fontSize > 0) run.setFontSize(fontSize);
            if (fontFamily != null && !fontFamily.isEmpty()) run.setFontFamily(fontFamily);
        }
    }

}
