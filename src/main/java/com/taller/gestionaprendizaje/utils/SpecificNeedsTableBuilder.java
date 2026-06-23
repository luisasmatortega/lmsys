package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class SpecificNeedsTableBuilder {
    public static void buildTable(XWPFDocument document) {
        // Table has 3 rows and 2 columns
        XWPFTable table = document.createTable(3, 2);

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
        long[] colWidths = { 5665, 5387 };
        for (long w : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(w));
        }

        // ROW 0: AJUSTES PARA NECESIDADES ESPECÍFICAS Header
        XWPFTableRow row0 = table.getRow(0);
        formatCell(row0.getCell(0), "AJUSTES PARA NECESIDADES ESPECÍFICAS", "C6D9F1", "000000", true, true, 9, 2, ParagraphAlignment.LEFT);
        row0.removeCell(1); // Remove merged cell

        // ROW 1: Column Sub-Headers
        XWPFTableRow row1 = table.getRow(1);
        formatCell(row1.getCell(0), "Para Estudiantes con TDAH", null, "000000", true, false, 9, 1, ParagraphAlignment.CENTER);
        formatCell(row1.getCell(1), "Para Estudiantes con TEA", null, "000000", true, false, 9, 1, ParagraphAlignment.CENTER);

        // ROW 2: Descriptions
        XWPFTableRow row2 = table.getRow(2);

        String tdahText = "El \"Botón de Autocontrol\" Físico: Entrega al estudiante un objeto pequeño (como una pelota antiestrés o un pulsador) que pueda apretar con fuerza cuando sienta la frustración de la \"regla injusta\". Esto le da una salida motriz inmediata a la emoción antes de pasar a la respiración.";
        formatCell(row2.getCell(0), tdahText, null, "000000", false, false, 9, 1, ParagraphAlignment.BOTH);

        String teaText = "Anticipación de la \"Injusticia\": Antes de iniciar el juego de \"Reglas Injustas\", acércate al estudiante y dile en voz baja: \"Ahora voy a cobrar algo que parecerá un error, pero es parte del ejercicio para practicar la calma. No es real\". Esto evita una crisis por el quiebre de la lógica o las reglas.";
        formatCell(row2.getCell(1), teaText, null, "000000", false, false, 9, 1, ParagraphAlignment.BOTH);
    }

    private static void formatCell(XWPFTableCell cell, String text, String bgColor, String textColor,
                                   boolean isBold, boolean isItalic, int fontSize, int span, ParagraphAlignment align) {
        CTTcPr ctPr = cell.getCTTc().getTcPr();
        if (ctPr == null) ctPr = cell.getCTTc().addNewTcPr();

        // 1. Background Color
        if (bgColor != null) {
            CTShd ctShd = ctPr.isSetShd() ? ctPr.getShd() : ctPr.addNewShd();
            ctShd.setVal(STShd.CLEAR);
            ctShd.setFill(bgColor);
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
