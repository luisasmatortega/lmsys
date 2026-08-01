package com.taller.gestionaprendizaje.exports.word.styling;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;

public class WordCellStyleBuilder {
    private String backgroundColor;
    private String textColor = WordColours.BLACK;
    private boolean bold;
    private boolean italic;
    private boolean underlined;
    private int fontSize = 9;
    private String fontFamily = WordFonts.OVERLOCK;
    private ParagraphAlignment alignment = ParagraphAlignment.CENTER;
    private int gridSpan = 1;
    private VerticalMergeType verticalMerge = VerticalMergeType.NONE;
    private TextDirectionType textDirection = TextDirectionType.NORMAL;
    private boolean diagonalBorder;

    private WordCellStyleBuilder() {}

    public static WordCellStyleBuilder create() {
        return new WordCellStyleBuilder();
    }

    public WordCellStyleBuilder backgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
        return this;
    }

    public WordCellStyleBuilder textColor(String textColor) {
        this.textColor = textColor;
        return this;
    }

    public WordCellStyleBuilder bold() {
        this.bold = true;
        return this;
    }

    public WordCellStyleBuilder italic() {
        this.italic = true;
        return this;
    }

    public WordCellStyleBuilder underlined() {
        this.underlined = true;
        return this;
    }

    public WordCellStyleBuilder fontSize(int fontSize) {
        this.fontSize = fontSize;
        return this;
    }

    public WordCellStyleBuilder fontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
        return this;
    }

    public WordCellStyleBuilder alignment(ParagraphAlignment alignment) {
        this.alignment = alignment;
        return this;
    }

    public WordCellStyleBuilder gridSpan(int gridSpan) {
        this.gridSpan = gridSpan;
        return this;
    }

    public WordCellStyleBuilder verticalMerge(VerticalMergeType verticalMerge) {
        this.verticalMerge = verticalMerge;
        return this;
    }

    public WordCellStyleBuilder textDirection(TextDirectionType textDirection) {
        this.textDirection = textDirection;
        return this;
    }

    public WordCellStyleBuilder diagonalBorder() {
        this.diagonalBorder = true;
        return this;
    }

    public WordCellStyleBuilder notBold() {
        this.bold = false;
        return this;
    }

    public WordCellStyleBuilder notItalic() {
        this.italic = false;
        return this;
    }

    public WordCellStyleBuilder noUnderline() {
        this.underlined = false;
        return this;
    }

    public WordCellStyleBuilder noDiagonalBorder() {
        this.diagonalBorder = false;
        return this;
    }

    public WordCellStyle build() {
        return new WordCellStyle(
                backgroundColor,
                textColor,
                bold,
                italic,
                underlined,
                fontSize,
                fontFamily,
                alignment,
                gridSpan,
                verticalMerge,
                textDirection,
                diagonalBorder
        );
    }
}
