package com.taller.gestionaprendizaje.exports.word.support;

import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class WordTableUtil {

    public static XWPFTable createFixedWidthTable(
            XWPFDocument document,
            int rows,
            int columns,
            long tableWidth,
            long[] columnWidths
    ) {
        XWPFTable table = document.createTable(rows, columns);

        applyFixedWidth(table, tableWidth);
        applyBorders(table);
        applyColumnGrid(table, columnWidths);

        return table;
    }

    private static void applyFixedWidth(XWPFTable table, long tableWidth) {
        CTTblPr tableProperties = table.getCTTbl().getTblPr();

        if (tableProperties == null) {
            tableProperties = table.getCTTbl().addNewTblPr();
        }

        CTTblWidth width = tableProperties.getTblW() != null
                ? tableProperties.getTblW()
                : tableProperties.addNewTblW();

        width.setW(BigInteger.valueOf(tableWidth));
        width.setType(STTblWidth.DXA);

        CTTblLayoutType layout = tableProperties.getTblLayout() != null
                ? tableProperties.getTblLayout()
                : tableProperties.addNewTblLayout();

        layout.setType(STTblLayoutType.FIXED);
    }

    private static void applyBorders(XWPFTable table) {
        table.setTopBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, WordColours.AUTO);
        table.setBottomBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, WordColours.AUTO);
        table.setLeftBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, WordColours.AUTO);
        table.setRightBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, WordColours.AUTO);
        table.setInsideHBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, WordColours.AUTO);
        table.setInsideVBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, WordColours.AUTO);
    }

    private static void applyColumnGrid(XWPFTable table, long[] columnWidths) {
        CTTblGrid tableGrid = table.getCTTbl().getTblGrid();

        if (tableGrid == null){
            tableGrid = table.getCTTbl().addNewTblGrid();
        }

        for (long columnWidth : columnWidths) {
            tableGrid.addNewGridCol().setW(BigInteger.valueOf(columnWidth));
        }
    }
}
