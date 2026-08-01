package com.taller.gestionaprendizaje.exports.word.support;

import com.taller.gestionaprendizaje.exports.word.styling.FloatImageTopRightUtil;
import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import org.apache.poi.common.usermodel.PictureType;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;

import static com.taller.gestionaprendizaje.exports.word.support.XmlBeanUtil.getOrAddElement;

public class HeaderFooterBuilder {

    private static final Logger log = LoggerFactory.getLogger(HeaderFooterBuilder.class);

    private static final int LOGO_WIDTH_EMU = 352000;
    private static final int LOGO_HEIGHT_EMU = 400000;

    private static final int BANNER_SPACING_BEFORE = 70;
    private static final int BANNER_SPACING_AFTER = 70;
    private static final int BANNER_FONT_SIZE = 11;
    private static final String BANNER_FONT_FAMILY = "Times New Roman";

    // Todo: replace with dynamic data
    private static final String LOGO_CLASSPATH = "images/badge_secondary_1_cyan.png";
    private static final String BANNER_TEXT = "EDUCACIÓN FÍSICA";

    public static void buildHeader(XWPFHeader header) throws Exception {
        insertLogo(header);
        insertBannerTable(header);
    }

    private static void insertBannerTable(XWPFHeader header) {
        XWPFTable bannerTable = header.createTable(1,1);
        bannerTable.setWidth("100%");

        CTTblPr tablePr = bannerTable.getCTTbl().getTblPr();
        if (tablePr != null) {
            CTTblBorders tblBorders = getOrAddElement(tablePr::isSetTblBorders, tablePr::getTblBorders, tablePr::addNewTblBorders);
            tblBorders.addNewTop().setVal(STBorder.NONE);
            tblBorders.addNewBottom().setVal(STBorder.NONE);
            tblBorders.addNewLeft().setVal(STBorder.NONE);
            tblBorders.addNewRight().setVal(STBorder.NONE);
            tblBorders.addNewInsideH().setVal(STBorder.NONE);
            tblBorders.addNewInsideV().setVal(STBorder.NONE);
        }

        XWPFTableCell xwpfTableCell = bannerTable.getRow(0).getCell(0);

        CTTcPr cellPr = getOrAddElement(
                xwpfTableCell.getCTTc()::isSetTcPr,
                xwpfTableCell.getCTTc()::getTcPr,
                xwpfTableCell.getCTTc()::addNewTcPr
        );

        CTShd shading = getOrAddElement(cellPr::isSetShd, cellPr::getShd, cellPr::addNewShd);
        shading.setVal(STShd.CLEAR);
        shading.setColor(WordColours.AUTO);
        shading.setFill(WordColours.CYAN);

        CTTcBorders borders = getOrAddElement(
                cellPr::isSetTcBorders,
                cellPr::getTcBorders,
                cellPr::addNewTcBorders
        );

        borders.addNewTop().setVal(STBorder.NONE);
        borders.addNewBottom().setVal(STBorder.NONE);
        borders.addNewLeft().setVal(STBorder.NONE);
        borders.addNewRight().setVal(STBorder.NONE);

        XWPFParagraph bannerPara = xwpfTableCell.getParagraphs().getFirst();
        bannerPara.setAlignment(ParagraphAlignment.CENTER);
        bannerPara.setSpacingBefore(BANNER_SPACING_BEFORE);
        bannerPara.setSpacingAfter(BANNER_SPACING_AFTER);

        XWPFRun textRun = bannerPara.createRun();
        textRun.setText(BANNER_TEXT);
        textRun.setBold(true);
        textRun.setColor(WordColours.WHITE);
        textRun.setFontSize(BANNER_FONT_SIZE);
        textRun.setFontFamily(BANNER_FONT_FAMILY);
    }

    private static void insertLogo(XWPFHeader header) throws IOException, InvalidFormatException {
        XWPFParagraph headerParagraph = header.getParagraphArray(0);
        if (headerParagraph == null){
            headerParagraph = header.createParagraph();
        }

        headerParagraph.setSpacingBefore(0);
        headerParagraph.setSpacingAfter(0);
        headerParagraph.setAlignment(ParagraphAlignment.LEFT);

        XWPFRun imageRun = headerParagraph.createRun();

        ClassPathResource classPathImgResource = new ClassPathResource(LOGO_CLASSPATH);

        if (!classPathImgResource.exists()) {
            log.warn("Header logo file missing from resources path: {}", LOGO_CLASSPATH);
            return;
        }

        try (InputStream inputStream = classPathImgResource.getInputStream()) {
            imageRun.addPicture(
                    inputStream,
                    PictureType.PNG,
                    LOGO_CLASSPATH,
                    LOGO_WIDTH_EMU,
                    LOGO_HEIGHT_EMU
            );

            FloatImageTopRightUtil.makePictureFloatTopRight(imageRun, LOGO_WIDTH_EMU, LOGO_HEIGHT_EMU);
        }
    }
}
