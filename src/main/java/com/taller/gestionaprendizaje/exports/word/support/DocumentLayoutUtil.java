package com.taller.gestionaprendizaje.exports.word.support;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBody;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageSz;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;

import static com.taller.gestionaprendizaje.exports.word.support.XmlBeanUtil.getOrAddElement;

public class DocumentLayoutUtil {

    private static final int TWIPS_PER_INCH = 1440;
    private static final int LETTER_WIDTH = 8 * TWIPS_PER_INCH + 720;
    private static final int LETTER_HEIGHT = 11 * TWIPS_PER_INCH;
    private static final int MARGIN_TOP_BOTTOM = 426;
    private static final int MARGIN_LEFT_RIGHT = 720;
    private static final int HEADER_MARGIN = 397;

    public static void applyStandardLetterSizeAndMargins(XWPFDocument document) {
        CTBody ctBody = document.getDocument().getBody();

        CTSectPr ctSectPr = getOrAddElement(ctBody::isSetSectPr, ctBody::getSectPr, ctBody::addNewSectPr);

        CTPageSz ctPageSz = getOrAddElement(ctSectPr::isSetPgSz, ctSectPr::getPgSz, ctSectPr::addNewPgSz);
        ctPageSz.setW(LETTER_WIDTH);
        ctPageSz.setH(LETTER_HEIGHT);

        CTPageMar ctPageMar = getOrAddElement(ctSectPr::isSetPgMar, ctSectPr::getPgMar, ctSectPr::addNewPgMar);
        ctPageMar.setTop(MARGIN_TOP_BOTTOM);
        ctPageMar.setBottom(MARGIN_TOP_BOTTOM);
        ctPageMar.setRight(MARGIN_LEFT_RIGHT);
        ctPageMar.setLeft(MARGIN_LEFT_RIGHT);
        ctPageMar.setHeader((HEADER_MARGIN));

        if (!ctSectPr.isSetTitlePg()) {
            ctSectPr.addNewTitlePg();
        }
    }
}
