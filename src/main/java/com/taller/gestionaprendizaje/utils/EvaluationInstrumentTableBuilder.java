package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class EvaluationInstrumentTableBuilder {

    public static void buildTable(XWPFDocument document) {
        // Table has 2 rows and 9 columns based on the XML grid
        XWPFTable table = document.createTable(2, 9);

        // --- LOCK THE WIDTHS (Fixed Layout) ---
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) {
            tblPr = table.getCTTbl().addNewTblPr();
        }

        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(10915));
        tblW.setType(STTblWidth.DXA);

        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        // --- SETUP GRID COLUMN WIDTHS ---
        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 1010, 2399, 347, 2201, 319, 1944, 376, 1888, 431 };
        for (long individualColWidth : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(individualColWidth));
        }

        // ROW 0
        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(255);
        formatCell(row0.getCell(0), "INSTR. DE EVA.", "0070C0", "FFFFFF", false, true, 9, ParagraphAlignment.RIGHT, "restart");
        formatCell(row0.getCell(1), "Lista de cotejo", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row0.getCell(2), "", null, "000000", false, false, 10, ParagraphAlignment.BOTH, null);
        formatCell(row0.getCell(3), "Escala valorativa", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row0.getCell(4), "x", null, "000000", true, true, 10, ParagraphAlignment.BOTH, null);
        formatCell(row0.getCell(5), "Rúbrica", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row0.getCell(6), "", null, "000000", false, false, 10, ParagraphAlignment.BOTH, null);
        formatCell(row0.getCell(7), "Portafolio o cuaderno", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row0.getCell(8), "", null, "000000", false, false, 10, ParagraphAlignment.BOTH, null);

        // ROW 1
        XWPFTableRow row1 = table.getRow(1);
        row1.setHeight(255);
        // cell 0 is "continue" to complete the vertical merge
        formatCell(row1.getCell(0), "", "0070C0", "FFFFFF", false, false, 9, ParagraphAlignment.RIGHT, "continue");
        formatCell(row1.getCell(1), "Ficha de observación", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row1.getCell(2), "", null, "000000", false, false, 10, ParagraphAlignment.BOTH, null);
        formatCell(row1.getCell(3), "Ficha de autoevaluación", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row1.getCell(4), "", null, "000000", false, false, 9, ParagraphAlignment.BOTH, null);
        formatCell(row1.getCell(5), "Registro anecdótico", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row1.getCell(6), "", null, "000000", false, false, 10, ParagraphAlignment.BOTH, null);
        formatCell(row1.getCell(7), "Cuestionario", null, "000000", false, true, 9, ParagraphAlignment.RIGHT, null);
        formatCell(row1.getCell(8), "", null, "000000", false, false, 10, ParagraphAlignment.BOTH, null);
    }

    private static void formatCell(
            XWPFTableCell cell, String text, String bgColor, String textColor,
            boolean isBold, boolean isItalic, int fontSize, ParagraphAlignment align, String vMerge
    ) {
        CTTcPr ctTcPr = cell.getCTTc().getTcPr();
        if (ctTcPr == null) ctTcPr = cell.getCTTc().addNewTcPr();

        // 1. Background
        if (bgColor != null) {
            CTShd ctShd = ctTcPr.isSetShd() ? ctTcPr.getShd() : ctTcPr.addNewShd();
            ctShd.setVal(STShd.CLEAR);
            ctShd.setColor("auto");
            ctShd.setFill(bgColor);
        }

        // 2. Vertical Alignment
        CTVerticalJc vJc = ctTcPr.getVAlign() != null ? ctTcPr.getVAlign() : ctTcPr.addNewVAlign();
        vJc.setVal(STVerticalJc.CENTER);

        if (vMerge != null) {
            CTVMerge vMergeObj = ctTcPr.getVMerge();
            if (vMergeObj == null) {
                vMergeObj = ctTcPr.addNewVMerge();
            }

            if (vMerge.equalsIgnoreCase("restart")) {
                vMergeObj.setVal(STMerge.RESTART);
            } else if (vMerge.equalsIgnoreCase("continue")) {
                vMergeObj.setVal(STMerge.CONTINUE);
            }
        }

        // 4. Text and Paragraph
        XWPFParagraph para = cell.getParagraphs().isEmpty() ? cell.addParagraph() : cell.getParagraphs().get(0);
        para.setAlignment(align);
        para.setSpacingAfter(0);
        para.setSpacingBefore(0);

        if (text != null && !text.isEmpty()) {
            XWPFRun run = para.createRun();
            run.setText(text);
            run.setFontFamily("Overlock");
            run.setFontSize(fontSize);
            run.setBold(isBold);
            run.setItalic(isItalic);
            if (textColor != null) run.setColor(textColor);
        }
    }

    private static void setTableBorders(XWPFTable table) {
        table.setTopBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setBottomBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setLeftBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setRightBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setInsideHBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setInsideVBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
    }
}
