package com.taller.gestionaprendizaje.exports.word.styling;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;

public class WordCellStyles {

    public static WordCellStyle sectionHeader(int gridSpan) {
        return WordCellStyleBuilder.create()
                .backgroundColor(WordColours.SECTION_BLUE)
                .textColor(WordColours.BLACK)
                .bold()
                .fontSize(11)
                .gridSpan(gridSpan)
                .alignment(ParagraphAlignment.LEFT)
                .build();
    }

    public static WordCellStyle darkBlueHeader() {
        return WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .fontSize(9)
                .alignment(ParagraphAlignment.CENTER)
                .build();
    }

    public static WordCellStyle blueHeader() {
        return WordCellStyleBuilder.create()
                .backgroundColor(WordColours.BLUE)
                .textColor(WordColours.WHITE)
                .bold()
                .fontSize(9)
                .alignment(ParagraphAlignment.CENTER)
                .build();
    }

    public static WordCellStyle normalCentered() {
        return WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .fontSize(9)
                .alignment(ParagraphAlignment.CENTER)
                .build();
    }

    public static WordCellStyle normalJustified() {
        return WordCellStyleBuilder.create()
                .textColor(WordColours.BLACK)
                .fontSize(9)
                .alignment(ParagraphAlignment.BOTH)
                .build();
    }
}
