package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageSz;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;

import java.math.BigInteger;

public class DocumentLayoutUtil {

    public static void applyStandardLetterSizeAndMargins(XWPFDocument document){
        CTSectPr ctSectPr = document.getDocument().getBody().isSetSectPr()
                ? document.getDocument().getBody().getSectPr()
                : document.getDocument().getBody().addNewSectPr();

        // Page Size (Letter)
        CTPageSz ctPageSz = ctSectPr.isSetPgSz()
                ? ctSectPr.getPgSz()
                : ctSectPr.addNewPgSz();
        ctPageSz.setW(BigInteger.valueOf(12240));
        ctPageSz.setH(BigInteger.valueOf(15840));

        // Margins
        CTPageMar ctPageMar = ctSectPr.isSetPgMar()
                ? ctSectPr.getPgMar()
                : ctSectPr.addNewPgMar();
        ctPageMar.setTop(BigInteger.valueOf(426));
        ctPageMar.setBottom(BigInteger.valueOf(426));
        ctPageMar.setRight(BigInteger.valueOf(720));
        ctPageMar.setLeft(BigInteger.valueOf(720));
        ctPageMar.setHeader(BigInteger.valueOf(397));
        ctPageMar.setFooter(BigInteger.valueOf(0));

        if (!ctSectPr.isSetTitlePg()) {
            ctSectPr.addNewTitlePg();
        }

    }

}
