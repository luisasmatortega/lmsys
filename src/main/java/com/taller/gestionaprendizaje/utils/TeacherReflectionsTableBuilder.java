package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class TeacherReflectionsTableBuilder {

    public static void buildTable(XWPFDocument document) {
        // Table has 5 rows and 2 columns based on the XML
        XWPFTable table = document.createTable(5, 2);

        // --- LOCK THE WIDTHS (Fixed Layout) ---
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) tblPr = table.getCTTbl().addNewTblPr();

        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(11052));
        tblW.setType(STTblWidth.DXA);

        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        // --- SETUP GRID COLUMN WIDTHS ---
        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 5395, 5657 };
        for (long w : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(w));
        }

        // ROW 0: Main Header
        XWPFTableRow row0 = table.getRow(0);
        formatCell(row0.getCell(0), "REFLEXIONES DEL DOCENTE", "C6D9F1", "000000", true, true, 9, 2, ParagraphAlignment.LEFT);
        row0.removeCell(1);

        // ROW 1: Questions Row
        XWPFTableRow row1 = table.getRow(1);
        formatCell(row1.getCell(0), "¿Qué lograron los estudiantes?", null, "000000", true, false, 9, 1, ParagraphAlignment.CENTER);
        formatCell(row1.getCell(1), "¿Qué dificultades se presentaron?", null, "000000", true, false, 9, 1, ParagraphAlignment.CENTER);

        // ROW 2: Empty space for answers (Simulating the 5-7 empty paragraphs from XML)
        XWPFTableRow row2 = table.getRow(2);
        addEmptyPlaceholders(row2.getCell(0), 5);
        addEmptyPlaceholders(row2.getCell(1), 7);

        // ROW 3: Bottom Question
        XWPFTableRow row3 = table.getRow(3);
        formatCell(row3.getCell(0), "¿En qué aspectos podría mejorar en la siguiente sesión?", null, "000000", true, false, 9, 2, ParagraphAlignment.CENTER);
        row3.removeCell(1);

        // ROW 4: Final empty space
        XWPFTableRow row4 = table.getRow(4);
        addEmptyPlaceholders(row4.getCell(0), 8);
        formatCell(row4.getCell(0), null, null, null, false, false, 9, 2, null);
        row4.removeCell(1);
    }

    /**
     * Adds empty paragraphs to a cell to create vertical writing space.
     */
    private static void addEmptyPlaceholders(XWPFTableCell cell, int count) {
        for (int i = 0; i < count; i++) {
            XWPFParagraph p = cell.addParagraph();
            p.setSpacingAfter(0);
            p.setSpacingBefore(0);
            // Set font for the empty paragraph marker to ensure consistent height
            XWPFRun r = p.createRun();
            r.setFontFamily("Overlock");
            r.setFontSize(9);
        }
    }

    private static void formatCell(XWPFTableCell cell, String text, String bgColor, String textColor,
                                   boolean isBold, boolean isItalic, int fontSize, int span, ParagraphAlignment align) {
        CTTcPr ctPr = cell.getCTTc().getTcPr();
        if (ctPr == null) ctPr = cell.getCTTc().addNewTcPr();

        if (bgColor != null) {
            CTShd shd = ctPr.isSetShd() ? ctPr.getShd() : ctPr.addNewShd();
            shd.setVal(STShd.CLEAR);
            shd.setFill(bgColor);
        }

        if (span > 1) {
            CTDecimalNumber ctSpan = ctPr.getGridSpan();
            if (ctSpan == null) ctSpan = ctPr.addNewGridSpan();
            ctSpan.setVal(BigInteger.valueOf(span));
        }

        CTVerticalJc vAlign = ctPr.getVAlign();
        if (vAlign == null) vAlign = ctPr.addNewVAlign();
        vAlign.setVal(STVerticalJc.CENTER);

        XWPFParagraph p = cell.getParagraphs().get(0);
        p.setSpacingAfter(0);
        p.setSpacingBefore(0);
        if (align != null) p.setAlignment(align);

        if (text != null) {
            XWPFRun r = p.createRun();
            r.setText(text);
            r.setBold(isBold);
            r.setItalic(isItalic);
            r.setFontSize(fontSize);
            r.setFontFamily("Overlock");
            if (textColor != null) r.setColor(textColor);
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
