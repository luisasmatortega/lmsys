package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static com.taller.gestionaprendizaje.utils.DatosGeneralesTableBuilder.setTableBorders;

public class ObjectivesTableBuilder {
    public static void buildTable(XWPFDocument document){
        XWPFTable table = document.createTable(5,8);

        //table.setWidth("100%");
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) {
            tblPr = table.getCTTbl().addNewTblPr();
        }

        // 1. Set the exact total width (10920 dxa = the sum of your colWidths array)
        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(10920));
        tblW.setType(STTblWidth.DXA);

        // 2. Lock layout to FIXED so Word respects the grid instead of squishing the "x" columns
        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 993, 1847, 426, 1701, 425, 567, 1417, 3544 };
        //long[] colWidths = { 1500, 1450, 650, 1500, 650, 1000, 1220, 2950 };
        for(long individualColWidth : colWidths){
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(individualColWidth));
        }

        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(283);
        formatCell(
                row0.getCell(0), "II. PROPÓSITOS", "C6D9F1", "000000",
                true, false, false, 12, 8, null,
                null, ParagraphAlignment.LEFT, "Overlock"
        );
        for(int i = 7 ; i >= 1; i--) row0.removeCell(i);

        // ROW 1: Table Headers
        XWPFTableRow row1 = table.getRow(1);
        row1.setHeight(283);
        formatCell(row1.getCell(0), "", "0070C0", "FFFFFF", false, false, false, 9, 1, null, null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row1.getCell(1), "DEL ÁREA", "FFFFFF", "000000", true, false, false, 8, 2, null, null, ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row1.getCell(2), "", "FFFFFF", "000000", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock"); // Will be removed due to span
        formatCell(row1.getCell(3), "TRANSVERSAL", "FFFFFF", "000000", true, false, false, 8, 2, null, null, ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row1.getCell(4), "", "FFFFFF", "000000", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock"); // Will be removed due to span
        formatCell(row1.getCell(5), "ENFOQUE", "0070C0", "FFFFFF", true, false, false, 8, 1, "restart", "btLr", ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row1.getCell(6), "Inclusivo o atención a la diversidad", "FFFFFF", "000000", true, true, true, 10, 1, "restart", null, ParagraphAlignment.CENTER, "Times New Roman");
        formatCell(row1.getCell(7), "VALORES", "0070C0", "FFFFFF", true, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Eras Bold ITC");
        // Remove spanned cells in reverse order to preserve indexing
        row1.removeCell(4); // the second cell of TRANSVERSAL
        row1.removeCell(2); // the second cell of DEL ÁREA

        // ROW 2: First set of content
        XWPFTableRow row2 = table.getRow(2);
        row2.setHeight(283);
        formatCell(row2.getCell(0), "COMPETENCIA", "002060", "FFFFFF", true, false, false, 9, 1, "restart", "btLr", ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row2.getCell(1), "Se desenvuelve de manera autónoma a través de su motricidad", "FFFFFF", "0070C0", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(2), "", "FFFFFF", "0070C0", true, false, false, 10, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(3), "Se desenvuelve en entornos virtuales generados por las TICs", "FFFFFF", "000000", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(4), "", "FFFFFF", "000000", true, false, false, 10, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(5), "", "0070C0", "FFFFFF", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(6), "", "FFFFFF", "000000", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row2.getCell(7), "Respeto por las diferencias", "FFFFFF", "000000", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        //formatCell(row2.getCell(7), "ACTITUD OBSERVABLE", "0070C0", "FFFFFF", true, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Eras Bold ITC");

        // ROW 3: Second set of content
        XWPFTableRow row3 = table.getRow(3);
        row3.setHeight(283);
        formatCell(row3.getCell(0), "", "002060", "FFFFFF", false, false, false, 9, 1, "continue", null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row3.getCell(1), "Asume una vida saludable.", "FFFFFF", "00B050", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(2), "x", "FFFFFF", "00B050", true, false, false, 10, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(3), "Gestiona su aprendizaje de manera autónoma", "FFFFFF", "7030A0", false, false, false, 8, 1, "restart", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(4), "X", "FFFFFF", "000000", true, false, false, 10, 1, "restart", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(5), "", "0070C0", "FFFFFF", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(6), "", "FFFFFF", "000000", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row3.getCell(7), "ACTITUD OBSERVABLE", "0070C0", "FFFFFF", true, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Eras Bold ITC");
        //formatCell(row3.getCell(7), "", "FFFFFF", "000000", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock");

        // ROW 4: Third set of content
        XWPFTableRow row4 = table.getRow(4);
        row4.setHeight(283);
        formatCell(row4.getCell(0), "", "002060", "FFFFFF", false, false, false, 9, 1, "continue", null, ParagraphAlignment.RIGHT, "Overlock");
        formatCell(row4.getCell(1), "Interactúa a través de sus habilidades socio motrices", "FFFFFF", "7030A0", false, false, false, 8, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(2), "x", "FFFFFF", "7030A0", true, false, false, 10, 1, null, null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(3), "", "FFFFFF", "7030A0", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(4), "", "FFFFFF", "7030A0", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(5), "", "0070C0", "FFFFFF", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(6), "", "FFFFFF", "000000", false, false, false, 8, 1, "continue", null, ParagraphAlignment.CENTER, "Overlock");
        formatCell(row4.getCell(7), "Reconocimiento al valor inherente de cada persona y de sus derechos, por encima de cualquier diferencia.", "FFFFFF", "7030A0", false, false, false, 9, 1, null, null, ParagraphAlignment.CENTER, "Overlock");

    }

    private static void formatCell(
            XWPFTableCell cell, String text, String bgColor, String textColour,
            boolean isBold, boolean isItalic, boolean isUnderlined, int fontSize, int gridSpan,
            Object vMerge, Object textDir, ParagraphAlignment align, String fontFamily
    ) {
        CTTcPr ctTcPr = cell.getCTTc().isSetTcPr()
                ? cell.getCTTc().getTcPr()
                : cell.getCTTc().addNewTcPr();

        if (bgColor != null && !bgColor.isEmpty()) {
            CTShd ctShd = ctTcPr.isSetShd() ? ctTcPr.getShd() : ctTcPr.addNewShd();
            ctShd.setVal(STShd.CLEAR);
            ctShd.setColor("auto");
            ctShd.setFill(bgColor);
        }

        // vertical alignment
        CTVerticalJc verticalJc = ctTcPr.isSetVAlign() ? ctTcPr.getVAlign() : ctTcPr.addNewVAlign();
        verticalJc.setVal(STVerticalJc.CENTER);

        // horizontal merge (gridSpan)
        if (gridSpan > 1){
            CTDecimalNumber ctDecimalNumber = ctTcPr.isSetGridSpan()
                    ? ctTcPr.getGridSpan()
                    : ctTcPr.addNewGridSpan();

            ctDecimalNumber.setVal(BigInteger.valueOf(gridSpan));
        }

        // Vertical merge
        if (vMerge != null){
            CTVMerge ctVMerge = ctTcPr.isSetVMerge() ? ctTcPr.getVMerge() : ctTcPr.addNewVMerge();

            if (vMerge.toString().equalsIgnoreCase("restart")){
                ctVMerge.setVal(STMerge.RESTART);
            } else if (vMerge.toString().equalsIgnoreCase("continue")) {
                ctVMerge.setVal(STMerge.CONTINUE);
            }
        }

        // 5. Text Direction (e.g., bottom-to-top)
        if (textDir != null) {
            CTTextDirection ctTextDirection = ctTcPr.isSetTextDirection()
                    ? ctTcPr.getTextDirection()
                    : ctTcPr.addNewTextDirection();
            if (textDir.toString().equalsIgnoreCase("btLr")) {
                ctTextDirection.setVal(STTextDirection.BT_LR);
            }
        }

        // 6. Paragraph Alignment and Spacing
        XWPFParagraph paragraph = cell.getParagraphs().getFirst();
        if (paragraph == null) {
            paragraph = cell.addParagraph();
        }
        if (align != null) {
            paragraph.setAlignment(align);
        }
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        // 7. Run Formatting (Text, Font, Styles)
        if (text != null && !text.isEmpty()) {
            XWPFRun run = paragraph.createRun();
            run.setText(text);

            if (textColour != null && !textColour.isEmpty()) {
                run.setColor(textColour);
            }

            run.setBold(isBold);
            run.setItalic(isItalic);

            if (isUnderlined) {
                run.setUnderline(UnderlinePatterns.SINGLE);
            }

            if (fontSize > 0) {
                run.setFontSize(fontSize);
            }

            if (fontFamily != null && !fontFamily.isEmpty()) {
                run.setFontFamily(fontFamily);
            }
        }


    }


}
