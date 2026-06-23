package com.taller.gestionaprendizaje.utils;

import org.apache.poi.common.usermodel.PictureType;
import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;

public class HeaderFooterBuilder {
    public static void buildProfessionalHeader(XWPFHeader header) throws Exception {
        insertLogo(header);
        insertBannerTable(header);
    }

    private static void insertBannerTable(XWPFHeader header) {
        XWPFTable bannerTable = header.createTable(1,1);
        bannerTable.setWidth("100%");

        CTTblPr tablePr = bannerTable.getCTTbl().getTblPr();
        if (tablePr != null) {
            CTTblBorders tblBorders =
                    tablePr.isSetTblBorders() ? tablePr.getTblBorders() : tablePr.addNewTblBorders();

            tblBorders.addNewTop().setVal(STBorder.NONE);
            tblBorders.addNewBottom().setVal(STBorder.NONE);
            tblBorders.addNewLeft().setVal(STBorder.NONE);
            tblBorders.addNewRight().setVal(STBorder.NONE);
            tblBorders.addNewInsideH().setVal(STBorder.NONE);
            tblBorders.addNewInsideV().setVal(STBorder.NONE);
        }

        XWPFTableCell xwpfTableCell = bannerTable.getRow(0).getCell(0);

        CTTcPr cellPr = xwpfTableCell.getCTTc().isSetTcPr()
                ? xwpfTableCell.getCTTc().getTcPr()
                : xwpfTableCell.getCTTc().addNewTcPr();
        CTShd shading = cellPr.isSetShd()
                ? cellPr.getShd()
                : cellPr.addNewShd();
        shading.setVal(STShd.CLEAR);
        shading.setColor("auto");
        shading.setFill("00B0F0");

        CTTcBorders borders = cellPr.isSetTcBorders() ? cellPr.getTcBorders() : cellPr.addNewTcBorders();
        borders.addNewTop().setVal(STBorder.NONE);
        borders.addNewBottom().setVal(STBorder.NONE);
        borders.addNewLeft().setVal(STBorder.NONE);
        borders.addNewRight().setVal(STBorder.NONE);

        XWPFParagraph bannerPara = xwpfTableCell.getParagraphs().getFirst();
        bannerPara.setAlignment(ParagraphAlignment.CENTER);
        bannerPara.setSpacingBefore(70);
        bannerPara.setSpacingAfter(70);

        XWPFRun textRun = bannerPara.createRun();
        textRun.setText("EDUCACIÓN FÍSICA");
        textRun.setBold(true);
        textRun.setColor("FFFFFF");
        textRun.setFontSize(12);
        textRun.setFontFamily("Times New Roman");
    }

    private static void insertLogo(XWPFHeader header) {
        XWPFParagraph headerParagraph = header.getParagraphArray(0);
        if (headerParagraph == null){
            headerParagraph = header.createParagraph();
        }

        headerParagraph.setSpacingBefore(0);
        headerParagraph.setSpacingAfter(0);
        headerParagraph.setAlignment(ParagraphAlignment.LEFT);

        XWPFRun imageRun = headerParagraph.createRun();

        try {
            ClassPathResource classPathImgResource = new ClassPathResource(
                    "images/logo.png"
            );

            if (classPathImgResource.exists()){
                try (InputStream inputStream = classPathImgResource.getInputStream()){
                    int widthEmu = 472000;
                    int heightEmu = 400000;

                    XWPFPicture picture = imageRun.addPicture(
                            inputStream,
                            PictureType.PNG,
                            "logo.png",
                            widthEmu,
                            heightEmu
                    );

                    FloatImageTopRightUtil.makePictureFloatTopRight(imageRun, widthEmu, heightEmu);
                }
            }

        } catch (Exception e){
            System.err.println("Header logo file missing from resources path: " + e.getMessage());
        }
    }
}
