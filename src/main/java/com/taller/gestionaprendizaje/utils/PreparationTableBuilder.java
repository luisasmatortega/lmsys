package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class PreparationTableBuilder {

    public static void buildTable(XWPFDocument document) {
        XWPFTable table = document.createTable(7, 7);

        // --- LOCK THE WIDTHS (Fixed Layout) ---
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) tblPr = table.getCTTbl().addNewTblPr();

        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(11070));
        tblW.setType(STTblWidth.DXA);

        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        // --- SETUP GRID COLUMN WIDTHS ---
        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 5665, 1560, 425, 1417, 426, 1134, 443 };
        for (long w : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(w));
        }

        // ROW 0: Main Header
        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(340);
        formatCell(row0.getCell(0), "PREPARACIÓN DE LA SESIÓN DE APRENDIZAJE:", "C6D9F1", "000000", true, 11, 7, null, ParagraphAlignment.LEFT);
        for (int i = 6; i >= 1; --i) row0.removeCell(i);

        // ROW 1: Sub Headers
        XWPFTableRow row1 = table.getRow(1);
        row1.setHeight(227);
        formatCell(row1.getCell(0), "¿Qué necesitamos hacer antes de la sesión?", "002060", "FFFFFF", false, 11, 1, null, ParagraphAlignment.CENTER);
        formatCell(row1.getCell(1), "¿Qué recursos o materiales se utilizarán?", "002060", "FFFFFF", false, 11, 6, null, ParagraphAlignment.CENTER);
        for (int i = 6; i >= 2; --i) row1.removeCell(i);

        // ROW 2: First List Item & Materials
        XWPFTableRow row2 = table.getRow(2);
        XWPFTableCell listCell = row2.getCell(0);
        formatCell(listCell, null, null, "000000", false, 9, 1, "restart", ParagraphAlignment.BOTH);
        // Add the three bullet points to the vertically merged cell
        addBulletPoint(listCell, "Organizar el espacio en el patio que van a necesitar para realizar todas las actividades.");
        addBulletPoint(listCell, "Prepara los materiales que vas a utilizar.");
        addBulletPoint(listCell, "Tomar en cuenta las características físicas y de salud de los integrantes");

        formatCell(row2.getCell(1), "Cuerdas", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row2.getCell(2), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row2.getCell(3), "Balones", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row2.getCell(4), "x", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row2.getCell(5), "Pelotas", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row2.getCell(6), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);

        // ROWS 3 & 4: Continue Vertical Merge & More Materials
        String[] materialsRow3 = {"Colchonetas", "", "Conos", "x", "Cronómetro", ""};
        setupMaterialRow(table.getRow(3), materialsRow3);

        String[] materialsRow4 = {"Platillos", "", "Tiza", "", "Palos", "x"};
        setupMaterialRow(table.getRow(4), materialsRow4);

        // ROW 5: Bibliografía Header
        XWPFTableRow row5 = table.getRow(5);
        formatCell(row5.getCell(0), "Consulta bibliográfica, enlace Web, otros", "002060", "FFFFFF", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row5.getCell(1), "Net", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row5.getCell(2), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row5.getCell(3), "Antifaz", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row5.getCell(4), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row5.getCell(5), "Raquetas", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row5.getCell(6), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);

        // ROW 6: Link & Final Materials
        XWPFTableRow row6 = table.getRow(6);
        XWPFTableCell linkCell = row6.getCell(0);
        // Clear default paragraph and add hyperlink
        linkCell.removeParagraph(0);
        addHyperlink(linkCell, "https://tumindfulness.com/los-beneficios-de-la-respiracion-cuadrada/");

        formatCell(row6.getCell(1), "Medicin ball", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row6.getCell(2), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row6.getCell(3), "Cartones", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row6.getCell(4), "", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row6.getCell(5), "Papelote", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        formatCell(row6.getCell(6), "x", null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
    }

    private static void setupMaterialRow(XWPFTableRow row, String[] items) {
        row.setHeight(252);
        // Vertical merge for the first column
        formatCell(row.getCell(0), "", null, null, false, 9, 1, "continue", null);
        for (int i = 0; i < items.length; i++) {
            formatCell(row.getCell(i + 1), items[i], null, "000000", false, 9, 1, null, ParagraphAlignment.CENTER);
        }
    }

    private static void addBulletPoint(XWPFTableCell cell, String text) {
        XWPFParagraph p = cell.addParagraph();
        p.setSpacingBefore(0);
        p.setSpacingAfter(0);
        p.setAlignment(ParagraphAlignment.BOTH);
        // Simulating the list from XML
        XWPFRun run = p.createRun();
        run.setText("• " + text);
        run.setFontFamily("Times New Roman");
        run.setFontSize(9);
    }

    private static void addHyperlink(XWPFTableCell cell, String url) {
        XWPFParagraph p = cell.addParagraph();
        XWPFRun run = p.createRun();
        run.setText(url);
        run.setUnderline(UnderlinePatterns.SINGLE);
        run.setColor("0563C1"); // Standard Office Hyperlink Blue
        run.setFontSize(8);
        run.setFontFamily("Arial");
    }

    private static void formatCell(XWPFTableCell cell, String text, String bgColor, String textColor,
                                   boolean isBold, int fontSize, int span, String vMerge, ParagraphAlignment align) {
        CTTcPr ctPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();

        if (bgColor != null) {
            CTShd shd = ctPr.isSetShd() ? ctPr.getShd() : ctPr.addNewShd();
            shd.setVal(STShd.CLEAR);
            shd.setFill(bgColor);
        }

        if (span > 1) {
            CTDecimalNumber ctSpan = ctPr.isSetGridSpan() ? ctPr.getGridSpan() : ctPr.addNewGridSpan();
            ctSpan.setVal(BigInteger.valueOf(span));
        }

        if (vMerge != null) {
            CTVMerge v = ctPr.isSetVMerge() ? ctPr.getVMerge() : ctPr.addNewVMerge();
            v.setVal(vMerge.equalsIgnoreCase("restart") ? STMerge.RESTART : STMerge.CONTINUE);
        }

        CTVerticalJc vAlign = ctPr.isSetVAlign() ? ctPr.getVAlign() : ctPr.addNewVAlign();
        vAlign.setVal(STVerticalJc.CENTER);

        if (text != null) {
            XWPFParagraph p = cell.getParagraphs().get(0);
            p.setSpacingAfter(0);
            if (align != null) p.setAlignment(align);
            XWPFRun r = p.createRun();
            r.setText(text);
            r.setBold(isBold);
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
