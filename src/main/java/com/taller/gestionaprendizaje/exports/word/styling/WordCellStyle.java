package com.taller.gestionaprendizaje.exports.word.styling;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;

public record WordCellStyle (
        String backgroundColor,
        String textColor,
        boolean bold,
        boolean italic,
        boolean underlined,
        int fontSize,
        String fontFamily,
        ParagraphAlignment alignment,
        int gridSpan,
        VerticalMergeType verticalMerge,
        TextDirectionType textDirection,
        boolean diagonalBorder
){
}
