package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class DuaAdjustmentsTableBuilder {
    public static void buildTable(XWPFDocument document) {
        // Table has 3 rows and 3 columns
        XWPFTable table = document.createTable(3, 3);

        // --- LOCK THE WIDTHS (Fixed Layout) ---
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) {
            tblPr = table.getCTTbl().addNewTblPr();
        }

        // Total width from XML: 11052 dxa
        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(11052));
        tblW.setType(STTblWidth.DXA);

        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        // --- SETUP GRID COLUMN WIDTHS ---
        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 3681, 3260, 4111 };
        for (long w : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(w));
        }

        // ROW 0: AJUSTES DUA APLICADOS Header
        XWPFTableRow row0 = table.getRow(0);
        formatCell(row0.getCell(0), "AJUSTES DUA APLICADOS", "C6D9F1", "000000", true, true, 9, 3, ParagraphAlignment.LEFT);
        row0.removeCell(2);
        row0.removeCell(1);

        // ROW 1: Column Sub-Headers
        XWPFTableRow row1 = table.getRow(1);
        formatCell(row1.getCell(0), "Múltiples medios de Compromiso", null, "000000", true, false, 10, 1, ParagraphAlignment.CENTER);
        formatCell(row1.getCell(1), "Múltiples medios de Representación", null, "000000", true, false, 10, 1, ParagraphAlignment.CENTER);
        formatCell(row1.getCell(2), "Múltiples medios de Acción y Expresión", null, "000000", true, false, 10, 1, ParagraphAlignment.CENTER);

        // ROW 2: DUA Descriptions
        XWPFTableRow row2 = table.getRow(2);

        String compromisoText = "Al simular situaciones de \"injusticia\", los alumnos entienden la relevancia práctica de la autorregulación en contextos reales de Carabayllo.";
        formatCell(row2.getCell(0), compromisoText, null, "000000", false, false, 9, 1, ParagraphAlignment.BOTH);

        String representacionText = "Uso de analogías (el \"termómetro emocional\") y el diagrama de respiración cuadrada para visualizar procesos internos.";
        formatCell(row2.getCell(1), representacionText, null, "000000", false, false, 9, 1, ParagraphAlignment.BOTH);

        String accionText = "Se permite que el estudiante exprese su frustración de forma física (en el juego) pero se le da la herramienta para transformarla de inmediato.";
        formatCell(row2.getCell(2), accionText, null, "000000", false, false, 9, 1, ParagraphAlignment.BOTH);
    }

    private static void formatCell(XWPFTableCell cell, String text, String bgColor, String textColor,
                                   boolean isBold, boolean isItalic, int fontSize, int span, ParagraphAlignment align) {
        CTTcPr ctPr = cell.getCTTc().getTcPr();
        if (ctPr == null) ctPr = cell.getCTTc().addNewTcPr();

        // 1. Background Color
        if (bgColor != null) {
            CTShd shd = ctPr.isSetShd() ? ctPr.getShd() : ctPr.addNewShd();
            shd.setVal(STShd.CLEAR);
            shd.setFill(bgColor);
        }

        // 2. Grid Span (Horizontal Merge)
        if (span > 1) {
            CTDecimalNumber ctSpan = ctPr.getGridSpan();
            if (ctSpan == null) ctSpan = ctPr.addNewGridSpan();
            ctSpan.setVal(BigInteger.valueOf(span));
        }

        // 3. Vertical Center Alignment
        CTVerticalJc vAlign = ctPr.getVAlign();
        if (vAlign == null) vAlign = ctPr.addNewVAlign();
        vAlign.setVal(STVerticalJc.CENTER);

        // 4. Paragraph and Text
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
