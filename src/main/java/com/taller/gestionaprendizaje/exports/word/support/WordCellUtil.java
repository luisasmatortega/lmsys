package com.taller.gestionaprendizaje.exports.word.support;

import com.taller.gestionaprendizaje.exports.word.styling.TextDirectionType;
import com.taller.gestionaprendizaje.exports.word.styling.VerticalMergeType;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyle;
import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import org.apache.poi.xwpf.usermodel.UnderlinePatterns;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

import static com.taller.gestionaprendizaje.exports.word.support.XmlBeanUtil.getOrAddElement;

public class WordCellUtil {

    private static final int DEFAULT_CELL_MARGIN_DXA = 30;

    public static void writeCell(XWPFTableCell cell, String text, WordCellStyle style) {

        CTTcPr cellProperties = getOrCreateCellProperties(cell);

        applyCellMargins(cellProperties, DEFAULT_CELL_MARGIN_DXA, DEFAULT_CELL_MARGIN_DXA, DEFAULT_CELL_MARGIN_DXA, DEFAULT_CELL_MARGIN_DXA);

        applyBackground(cellProperties, style.backgroundColor());
        applyVerticalAlignment(cellProperties);
        applyGridSpan(cellProperties, style.gridSpan());
        applyVerticalMerge(cellProperties, style.verticalMerge());
        applyTextDirection(cellProperties, style.textDirection());
        applyDiagonalBorder(cellProperties, style.diagonalBorder());

        XWPFParagraph paragraph = getOrCreateFirstParagraph(cell);

        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        if (style.alignment() != null) {
            paragraph.setAlignment(style.alignment());
        }

        if (text != null && !text.isEmpty()) {
            XWPFRun run = paragraph.createRun();
            run.setText(text);
            applyRunStyle(run, style);
        }
    }

    private static CTTcPr getOrCreateCellProperties(XWPFTableCell cell) {
        return getOrAddElement(cell.getCTTc()::isSetTcPr, cell.getCTTc()::getTcPr, cell.getCTTc()::addNewTcPr);
    }

    private static XWPFParagraph getOrCreateFirstParagraph(XWPFTableCell cell) {
        if (cell.getParagraphs() == null || cell.getParagraphs().isEmpty()) {
            return cell.addParagraph();
        }

        return cell.getParagraphs().get(0);
    }

    private static void applyBackground(CTTcPr cellProperties, String backgroundColor) {
        if (backgroundColor == null || backgroundColor.isBlank()) {
            return;
        }

        CTShd shading =  getOrAddElement(cellProperties::isSetShd, cellProperties::getShd, cellProperties::addNewShd);

        shading.setVal(STShd.CLEAR);
        shading.setColor(WordColours.AUTO);
        shading.setFill(backgroundColor);
    }

    private static void applyVerticalAlignment(CTTcPr cellProperties) {
        CTVerticalJc verticalAlignment = getOrAddElement(
                cellProperties::isSetVAlign,
                cellProperties::getVAlign,
                cellProperties::addNewVAlign
        );

        verticalAlignment.setVal(STVerticalJc.CENTER);
    }

    private static void applyGridSpan(CTTcPr cellProperties, int gridSpan) {
        if (gridSpan <= 1) {
            return;
        }

        CTDecimalNumber span = getOrAddElement(
                cellProperties::isSetGridSpan,
                cellProperties::getGridSpan,
                cellProperties::addNewGridSpan
        );

        span.setVal(BigInteger.valueOf(gridSpan));
    }

    private static void applyVerticalMerge(CTTcPr cellProperties, VerticalMergeType verticalMerge) {
        if (verticalMerge == null || verticalMerge == VerticalMergeType.NONE) {
            return;
        }

        CTVMerge merge = getOrAddElement(
                cellProperties::isSetVMerge,
                cellProperties::getVMerge,
                cellProperties::addNewVMerge
        );

        if (verticalMerge == VerticalMergeType.RESTART) {
            merge.setVal(STMerge.RESTART);
        } else if (verticalMerge == VerticalMergeType.CONTINUE) {
            merge.setVal(STMerge.CONTINUE);
        }
    }

    private static void applyTextDirection(CTTcPr cellProperties, TextDirectionType textDirection) {
        if (textDirection == null || textDirection == TextDirectionType.NORMAL) {
            return;
        }

        CTTextDirection direction = getOrAddElement(
                cellProperties::isSetTextDirection,
                cellProperties::getTextDirection,
                cellProperties::addNewTextDirection
        );

        if (textDirection == TextDirectionType.BOTTOM_TO_TOP) {
            direction.setVal(STTextDirection.BT_LR);
        }
    }

    private static void applyDiagonalBorder(CTTcPr cellProperties, boolean diagonalBorder) {
        if (!diagonalBorder) {
            return;
        }

        CTTcBorders borders = getOrAddElement(
                cellProperties::isSetTcBorders,
                cellProperties::getTcBorders,
                cellProperties::addNewTcBorders
        );

        CTBorder diagonal = getOrAddElement(
                borders::isSetTl2Br,
                borders::getTl2Br,
                borders::addNewTl2Br
        );

        diagonal.setVal(STBorder.SINGLE);
        diagonal.setSz(BigInteger.valueOf(4));
        diagonal.setSpace(BigInteger.ZERO);
        diagonal.setColor(WordColours.AUTO);
    }

    private static void applyRunStyle(XWPFRun run, WordCellStyle style) {
        if (style.textColor() != null && !style.textColor().isBlank()) {
            run.setColor(style.textColor());
        }

        run.setBold(style.bold());
        run.setItalic(style.italic());

        if (style.underlined()) {
            run.setUnderline(UnderlinePatterns.SINGLE);
        }

        if (style.fontSize() > 0) {
            run.setFontSize(style.fontSize());
        }

        if (style.fontFamily() != null && !style.fontFamily().isBlank()) {
            run.setFontFamily(style.fontFamily());
        }
    }

    private static void applyCellMargins(CTTcPr cellProperties, int top, int bottom, int left, int right) {
        CTTcMar cellMar = getOrAddElement(
                cellProperties::isSetTcMar,
                cellProperties::getTcMar,
                cellProperties::addNewTcMar
        );

        setDxaWidthPadding(cellMar::isSetTop, cellMar::getTop, cellMar::addNewTop, top);
        setDxaWidthPadding(cellMar::isSetBottom, cellMar::getBottom, cellMar::addNewBottom, bottom);
        setDxaWidthPadding(cellMar::isSetLeft, cellMar::getLeft, cellMar::addNewLeft, left);
        setDxaWidthPadding(cellMar::isSetRight, cellMar::getRight, cellMar::addNewRight, right);
    }

    private static void setDxaWidthPadding(
            BooleanSupplier isSet,
            Supplier<CTTblWidth> getter,
            Supplier<CTTblWidth> adder,
            int value
    ){
        CTTblWidth width = getOrAddElement(isSet, getter, adder);
        width.setType(STTblWidth.DXA);
        width.setW(value);
    }

}
