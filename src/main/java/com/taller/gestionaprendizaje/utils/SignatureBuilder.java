package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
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
        // 1. Add some vertical padding before signatures
        XWPFParagraph padding = document.createParagraph();
        padding.setSpacingBefore(400);

        // 2. The Line Paragraph (Underscores)
        XWPFParagraph linePara = document.createParagraph();
        //linePara.setAlignment(ParagraphAlignment.LEFT);
        linePara.setSpacingAfter(0);

        setCenterTab(linePara, 2500, 8000);

        XWPFRun lineRun = linePara.createRun();
        lineRun.setFontFamily("Overlock");
        lineRun.setFontSize(9);
        lineRun.addTab(); // Move to the first tab position
        lineRun.setText("_____________________________________");
        lineRun.addTab(); // Move to the second tab position
        lineRun.setText("________________________________________");

        // 3. The Labels Paragraph (Prof. and Dirección)
        XWPFParagraph labelPara = document.createParagraph();
        labelPara.setSpacingBefore(0);
        // Use the same tab positions so text aligns under the lines
        setCenterTab(labelPara, 2500, 8000);


        XWPFRun labelRun = labelPara.createRun();
        labelRun.setFontFamily("Overlock");
        labelRun.setItalic(true);
        labelRun.setFontSize(9);

        labelRun.addTab(); // Align under the first line
        labelRun.setText("Prof. " + teacherName);

        labelRun.addTab(); // Align under the second line
        labelRun.setText("V° B° Dirección");
    }

    private static void setCenterTab(XWPFParagraph paragraph, int pos1, int pos2) {
        CTPPr ppr = paragraph.getCTP().getPPr();
        if (ppr == null) ppr = paragraph.getCTP().addNewPPr();

        CTTabs tabs = ppr.getTabs();
        if (tabs == null) tabs = ppr.addNewTabs();

        // Left signature tab
        CTTabStop tab1 = tabs.addNewTab();
        tab1.setVal(STTabJc.CENTER);
        tab1.setPos(BigInteger.valueOf(pos1));

        // Right signature tab
        CTTabStop tab2 = tabs.addNewTab();
        tab2.setVal(STTabJc.CENTER);
        tab2.setPos(BigInteger.valueOf(pos2));
    }
}
