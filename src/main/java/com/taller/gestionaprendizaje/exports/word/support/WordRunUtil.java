package com.taller.gestionaprendizaje.exports.word.support;

import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STShd;

public class WordRunUtil {

    public static void addHighlightedRun(
            XWPFParagraph paragraph,
            String text,
            String highlightColor,
            String fontFamily,
            int fontSize
    ) {
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setFontFamily(fontFamily);
        run.setFontSize(fontSize);
        run.setColor(WordColours.BLACK);

        if (highlightColor != null && !highlightColor.isBlank()) {
            CTRPr runProperties = run.getCTR().isSetRPr()
                    ? run.getCTR().getRPr()
                    : run.getCTR().addNewRPr();

            CTShd shading = runProperties.sizeOfShdArray() > 0
                    ? runProperties.getShdArray(0)
                    : runProperties.addNewShd();

            shading.setVal(STShd.CLEAR);
            shading.setColor(WordColours.AUTO);
            shading.setFill(highlightColor);
        }
    }
}
