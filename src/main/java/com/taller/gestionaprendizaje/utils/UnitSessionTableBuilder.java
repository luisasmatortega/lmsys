package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static com.taller.gestionaprendizaje.utils.DatosGeneralesTableBuilder.setTableBorders;

public class UnitSessionTableBuilder {
    public static void buildTable(XWPFDocument document){
        XWPFTable table = document.createTable(3,3);


        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) {
            tblPr = table.getCTTbl().addNewTblPr();
        }

        // table width
        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(10915));
        tblW.setType(STTblWidth.DXA);

        CTTblLayoutType layoutType = tblPr.getTblLayout() != null
                ? tblPr.getTblLayout()
                : tblPr.addNewTblLayout();
        layoutType.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 1134, 4962, 4819};
        for (long individualColWidth : colWidths){
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(individualColWidth));
        }

        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(227);

        // Notice the 'true' at the end of the first cell to activate the Diagonal Border
        formatCell(row0.getCell(0), "", "EEECE1", "000000", false, false, 8, ParagraphAlignment.CENTER, "Overlock", true);
        formatCell(row0.getCell(1), "DE LA UNIDAD", "002060", "FFFFFF", true, true, 9, ParagraphAlignment.CENTER, "Overlock", false);
        formatCell(row0.getCell(2), "DE LA SESIÓN", "002060", "FFFFFF", true, true, 9, ParagraphAlignment.CENTER, "Overlock", false);

        // ROW 1: Título
        XWPFTableRow row1 = table.getRow(1);
        row1.setHeight(414);
        formatCell(row1.getCell(0), "TÍTULO", "0070C0", "FFFFFF", true, true, 8, ParagraphAlignment.CENTER, "Overlock", false);
        formatCell(row1.getCell(1), "\"Diferentes en la cancha, iguales en el equipo: ¡Todos somos JEDPA!\"", null, "000000", true, true, 10, ParagraphAlignment.CENTER, "Overlock", false);
        formatCell(row1.getCell(2), "\"Pausa para el corazón\"", null, "000000", true, true, 10, ParagraphAlignment.CENTER, "Overlock", false);

        // ROW 2: Propósito
        XWPFTableRow row2 = table.getRow(2);
        row2.setHeight(414);
        formatCell(row2.getCell(0), "PROPÓSITO", "0070C0", "FFFFFF", true, true, 8, ParagraphAlignment.CENTER, "Overlock", false);

        String propositoUnidad = "¿Cómo podemos transformar la competencia en un espacio donde todos tengamos un rol protagónico según nuestro talento? ¿De qué manera la práctica deportiva inclusiva contribuye a nuestra salud física y equilibrio emocional en nuestra comunidad de Santa Isabel?";
        // Note: ParagraphAlignment.BOTH is used here to Justify the text
        formatCell(row2.getCell(1), propositoUnidad, null, "000000", false, true, 8, ParagraphAlignment.BOTH, "Overlock", false);

        String propositoSesion = "Que el estudiante identifique y regule sus emociones (frustración, euforia, ansiedad) durante situaciones de juego real, aplicando técnicas de respiración y diálogo para mantener el bienestar personal y del equipo.";
        // Note: ParagraphAlignment.BOTH is used here to Justify the text
        formatCell(row2.getCell(2), propositoSesion, null, "000000", false, true, 9, ParagraphAlignment.BOTH, "Overlock", false);

    }

    private static void formatCell(
            XWPFTableCell cell, String text, String bgColour, String textColour,
            boolean isBold, boolean isItalic, int fontSize,
            ParagraphAlignment alignment, String fontFamily, boolean hasDiagonalBorder
    ){
        CTTcPr ctTcPr = cell.getCTTc().isSetTcPr()
                ? cell.getCTTc().getTcPr()
                : cell.getCTTc().addNewTcPr();

        // background colour
        if (bgColour != null && !bgColour.isEmpty()){
            CTShd ctShd = ctTcPr.isSetShd() ? ctTcPr.getShd() : ctTcPr.addNewShd();
            ctShd.setVal(STShd.CLEAR);
            ctShd.setColor("auto");
            ctShd.setFill(bgColour);
        }

        // Vertical alignment
        CTVerticalJc verticalJc = ctTcPr.isSetVAlign()
                ? ctTcPr.getVAlign()
                : ctTcPr.addNewVAlign();
        verticalJc.setVal(STVerticalJc.CENTER);

        // diagonal border
        if (hasDiagonalBorder){
            CTTcBorders borders = ctTcPr.isSetTcBorders()
                    ? ctTcPr.getTcBorders()
                    : ctTcPr.addNewTcBorders();
            CTBorder tl2br = borders.isSetTl2Br()
                    ? borders.getTl2Br()
                    : borders.addNewTl2Br();
            tl2br.setVal(STBorder.SINGLE);
            tl2br.setSz(BigInteger.valueOf(4));
            tl2br.setSpace(BigInteger.valueOf(0));
            tl2br.setColor("auto");
        }

        // paragraph
        XWPFParagraph paragraph = cell.getParagraphs().getFirst();
        if (paragraph == null) {
            paragraph = cell.addParagraph();
        }
        if (alignment != null) {
            paragraph.setAlignment(alignment);
        }
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        // 5. Run Formatting
        if (text != null && !text.isEmpty()) {
            XWPFRun run = paragraph.createRun();
            run.setText(text);

            if (textColour != null && !textColour.isEmpty()) {
                run.setColor(textColour);
            }

            run.setBold(isBold);
            run.setItalic(isItalic);

            if (fontSize > 0) {
                run.setFontSize(fontSize);
            }

            if (fontFamily != null && !fontFamily.isEmpty()) {
                run.setFontFamily(fontFamily);
            }
        }

    }

}
