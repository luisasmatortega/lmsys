package com.taller.gestionaprendizaje.utils;

import org.apache.poi.common.usermodel.PictureType;
import org.apache.poi.util.Units;
import org.apache.poi.wp.usermodel.HeaderFooterType;
import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;
import org.springframework.core.io.ClassPathResource;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

public class WordDocumentSkeletonGenerator {
    public static byte[] generateTemplate() throws IOException{
        try (
                XWPFDocument xwpfDocument = new XWPFDocument();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()
        ){
            DocumentLayoutUtil.applyStandardLetterSizeAndMargins(xwpfDocument);


            XWPFHeader firstPageHeader = xwpfDocument.createHeader(
                    HeaderFooterType.FIRST
            );
            HeaderFooterBuilder.buildProfessionalHeader(firstPageHeader);

            addMainTitle(xwpfDocument, 4, 2, 2026);

            DatosGeneralesTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            ObjectivesTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            UnitSessionTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            EvaluationTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            EvaluationInstrumentTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            PreparationTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            SequenceTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            DuaAdjustmentsTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            SpecificNeedsTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);

            TeacherReflectionsTableBuilder.buildTable(xwpfDocument);

            addSmallSpace(xwpfDocument);
            addSmallSpace(xwpfDocument);
            addSmallSpace(xwpfDocument);

            SignatureBuilder.buildSignatures(xwpfDocument, "Josefina Ortega Sánchez");

            xwpfDocument.write(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static void addMainTitle(XWPFDocument document, int lessonPlanNumber, int unitNumber, int year){
        XWPFParagraph titleParagraph = document.createParagraph();


        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        titleParagraph.setSpacingAfter(0);

        XWPFRun titleRun = titleParagraph.createRun();

        String titleText = String.format("SESIÓN N° %d - UNIDAD %d - %d", lessonPlanNumber, unitNumber, year);
        titleRun.setText(titleText);
        titleRun.setBold(true);
        titleRun.setFontFamily("Overlock");
        titleRun.setFontSize(12);
    }

    public static void addSmallSpace(XWPFDocument document){
        XWPFParagraph separator = document.createParagraph();
        separator.setAlignment(ParagraphAlignment.CENTER);
        separator.setSpacingBefore(0);
        separator.setSpacingAfter(0);

        CTPPr ctpPr = separator.getCTP().isSetPPr()
                ? separator.getCTP().getPPr()
                : separator.getCTP().addNewPPr();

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
