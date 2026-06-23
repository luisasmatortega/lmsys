package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class DatosGeneralesTableBuilder {
    public static void buildTable(XWPFDocument document){
        XWPFTable table = document.createTable(5,7);

        table.setWidth("100%");

        setTableBorders(table);

        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 3544, 709, 1701, 1417, 851, 850, 1843 };
        for (long individualColWidth : colWidths){
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(individualColWidth));
        }

        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(170);
        formatCell(
                row0.getCell(0), "I.    DATOS GENERALES", "C6D9F1",
                "FFFFFF", true, false, 11, 7
        );
        for(int i = 6; i >= 1; --i) {row0.removeCell(i);}

        XWPFTableRow row1 = table.getRow(1);
        row1.setHeight(283);
        formatCell(
                row1.getCell(0), "UGEL", "002060", "FFFFFF",
                false, false, 10, 1
        );
        formatCell(
                row1.getCell(1), "I. E.", "002060", "FFFFFF",
                true, false, 10, 3
        );
        formatCell(
                row1.getCell(4), "DIRECTOR (A)", "002060", "FFFFFF",
                false, false, 10, 3
        );
        row1.removeCell(6);
        row1.removeCell(5);
        row1.removeCell(3);
        row1.removeCell(2);

        XWPFTableRow row2 = table.getRow(2);
        row2.setHeight(283);
        formatCell(row2.getCell(0), "04", "FFFFFF", "000000", true, true, 11, 1);
        formatCell(row2.getCell(1), "Virgen del Socorro", "FFFFFF", "000000", true, true, 11, 3);
        formatCell(row2.getCell(4), "Ana Lucila Martínez Holguín", "FFFFFF", "000000", true, true, 11, 3);
        row2.removeCell(6);
        row2.removeCell(5);
        row2.removeCell(3);
        row2.removeCell(2);

        XWPFTableRow row3 = table.getRow(3);
        row3.setHeight(283);
        formatCell(row3.getCell(0), "DOCENTE", "002060", "FFFFFF", false, false, 9, 1);
        formatCell(row3.getCell(1), "CICLO", "002060", "FFFFFF", false, false, 9, 1);
        formatCell(row3.getCell(2), "GRADO/SECCIÓN", "002060", "FFFFFF", false, false, 8, 1);
        formatCell(row3.getCell(3), "UNIDAD ", "002060", "FFFFFF", false, false, 9, 1);
        formatCell(row3.getCell(4), "SESIÓN ", "002060", "FFFFFF", false, false, 9, 1);
        formatCell(row3.getCell(5), "HORAS", "002060", "FFFFFF", false, false, 9, 1);
        formatCell(row3.getCell(6), "FECHA", "002060", "FFFFFF", false, false, 9, 1);

        XWPFTableRow row4 = table.getRow(4);
        row4.setHeight(283);
        formatCell(row4.getCell(0), "Josefina Ortega Sánchez", "FFFFFF", "000000", true, true, 11, 1);
        formatCell(row4.getCell(1), "VII", "FFFFFF", "000000", true, true, 11, 1);
        formatCell(row4.getCell(2), "3° ÚNICA", "FFFFFF", "000000", true, true, 10, 1);
        formatCell(row4.getCell(3), "2", "FFFFFF", "000000", true, true, 10, 1);
        formatCell(row4.getCell(4), "4", "FFFFFF", "000000", true, true, 11, 1);
        formatCell(row4.getCell(5), "3 hp", "FFFFFF", "000000", true, true, 11, 1);
        formatCell(row4.getCell(6), "04/05/2026", "FFFFFF", "000000", true, true, 11, 1);


    }

    public static void formatCell(
            XWPFTableCell cell, String text, String bgColor,
            String textColor, boolean isBold, boolean isItalic, int fontSize, int gridSpan
    ) {
        CTTcPr ctTcPr = cell.getCTTc().isSetTcPr()
                ? cell.getCTTc().getTcPr()
                : cell.getCTTc().addNewTcPr();

        CTShd ctShd = ctTcPr.isSetShd()
                ? ctTcPr.getShd()
                : ctTcPr.addNewShd();
        ctShd.setVal(STShd.CLEAR);
        ctShd.setColor("auto");
        ctShd.setFill(bgColor);

        CTVerticalJc verticalJc = ctTcPr.isSetVAlign()
                ? ctTcPr.getVAlign()
                : ctTcPr.addNewVAlign();
        verticalJc.setVal(STVerticalJc.CENTER);

        if (gridSpan > 1){
            CTDecimalNumber ctDecimalNumber = ctTcPr.isSetGridSpan()
                    ? ctTcPr.getGridSpan()
                    : ctTcPr.addNewGridSpan();

            ctDecimalNumber.setVal(BigInteger.valueOf(gridSpan));
        }

        XWPFParagraph paragraph = cell.getParagraphs().getFirst();
        paragraph.setAlignment(ParagraphAlignment.CENTER);
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setColor(textColor);
        run.setBold(isBold);
        run.setItalic(isItalic);
        run.setFontSize(fontSize);
        run.setFontFamily("Overlock");
    }

    public static void setTableBorders(XWPFTable table) {
        table.setTopBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setBottomBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setLeftBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setRightBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setInsideHBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setInsideVBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
    }


}
