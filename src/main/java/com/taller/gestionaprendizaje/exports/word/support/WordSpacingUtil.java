package com.taller.gestionaprendizaje.exports.word.support;

import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTParaRPr;

import java.math.BigInteger;

import static java.io.File.separator;

public class WordSpacingUtil {

    public static void addSmallSpace(XWPFDocument document){
        XWPFParagraph paragraphSeparator= document.createParagraph();

        paragraphSeparator.setAlignment(ParagraphAlignment.CENTER);
        paragraphSeparator.setSpacingBefore(0);
        paragraphSeparator.setSpacingAfter(0);


        CTPPr ctpPr = paragraphSeparator.getCTP().isSetPPr()
                ? paragraphSeparator.getCTP().getPPr()
                : paragraphSeparator.getCTP().addNewPPr();

        CTParaRPr ctParaRPr = ctpPr.isSetRPr() ? ctpPr.getRPr() : ctpPr.addNewRPr();

        CTFonts ctFonts = ctParaRPr.sizeOfRFontsArray() > 0
                ? ctParaRPr.getRFontsArray(0)
                : ctParaRPr.addNewRFonts();

        ctFonts.setAscii("Overlock");
        ctFonts.setHAnsi("Overlock");
        ctFonts.setCs("Overlock");
        ctFonts.setEastAsia("Overlock");

        CTHpsMeasure ctHpsMeasure = ctParaRPr.sizeOfSzArray() > 0
                ? ctParaRPr.getSzArray(0)
                : ctParaRPr.addNewSz();

        ctHpsMeasure.setVal(BigInteger.valueOf(8));
    }
}
