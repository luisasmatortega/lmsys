package com.taller.gestionaprendizaje.exports.word.support;

import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;

public class WordParagraphUtil {

    public static void addParagraph(
            XWPFTableCell cell,
            String text,
            int fontSize,
            boolean bold,
            ParagraphAlignment alignment
    ) {
        XWPFParagraph paragraph = cell.addParagraph();
        paragraph.setSpacingAfter(0);
        paragraph.setSpacingBefore(0);
        paragraph.setAlignment(alignment);

        if (text != null && !text.isEmpty()) {
            XWPFRun run = paragraph.createRun();
            run.setText(text);
            run.setFontSize(fontSize);
            run.setBold(bold);
            run.setFontFamily(WordFonts.OVERLOCK);
        }
    }

    public static void addEmptyParagraphs(XWPFTableCell cell, int count, int fontSize) {
        for (int i = 0; i < count; i++) {
            XWPFParagraph paragraph = cell.addParagraph();
            paragraph.setSpacingAfter(0);
            paragraph.setSpacingBefore(0);

            XWPFRun run = paragraph.createRun();
            run.setFontFamily(WordFonts.OVERLOCK);
            run.setFontSize(fontSize);
        }
    }
}
