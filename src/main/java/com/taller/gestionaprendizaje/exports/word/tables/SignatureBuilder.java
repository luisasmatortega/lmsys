package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabStop;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabs;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabJc;

import java.math.BigInteger;

public class SignatureBuilder {
    public static void buildSignatures(XWPFDocument document, String teacherName) {
        XWPFParagraph padding = document.createParagraph();
        padding.setSpacingBefore(400);
        padding.setSpacingAfter(0);

        XWPFParagraph linePara = document.createParagraph();
        linePara.setSpacingBefore(0);
        linePara.setSpacingAfter(0);
        setCenterTab(linePara, 2500, 8000);

        XWPFRun lineRun = linePara.createRun();
        lineRun.setFontFamily(WordFonts.OVERLOCK);
        lineRun.setFontSize(9);
        lineRun.addTab();
        lineRun.setText("_____________________________________");
        lineRun.addTab();
        lineRun.setText("________________________________________");

        XWPFParagraph labelPara = document.createParagraph();
        labelPara.setSpacingBefore(0);
        labelPara.setSpacingAfter(0);
        setCenterTab(labelPara, 2500, 8000);

        XWPFRun labelRun = labelPara.createRun();
        labelRun.setFontFamily(WordFonts.OVERLOCK);
        labelRun.setItalic(true);
        labelRun.setFontSize(9);

        labelRun.addTab();
        labelRun.setText("Prof. " + teacherName);

        labelRun.addTab();
        labelRun.setText("V° B° Dirección");
    }

    private static void setCenterTab(XWPFParagraph paragraph, int pos1, int pos2) {
        CTPPr ppr = paragraph.getCTP().isSetPPr() ? paragraph.getCTP().getPPr() : paragraph.getCTP().addNewPPr();
        CTTabs tabs = ppr.isSetTabs() ? ppr.getTabs() : ppr.addNewTabs();

        CTTabStop tab1 = tabs.addNewTab();
        tab1.setVal(STTabJc.CENTER);
        tab1.setPos(BigInteger.valueOf(pos1));

        CTTabStop tab2 = tabs.addNewTab();
        tab2.setVal(STTabJc.CENTER);
        tab2.setPos(BigInteger.valueOf(pos2));
    }
}
