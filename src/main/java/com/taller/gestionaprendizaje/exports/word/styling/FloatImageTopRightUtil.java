package com.taller.gestionaprendizaje.exports.word.styling;

import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.xmlbeans.XmlCursor;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.*;

import javax.xml.namespace.QName;

public class FloatImageTopRightUtil {
    public static void makePictureFloatTopRight(XWPFRun run, int widthEmu, int heightEmu){
        CTInline inline = run.getCTR().getDrawingArray(0).getInlineArray(0);

        CTAnchor anchor =
                run.getCTR().getDrawingArray(0).addNewAnchor();


        anchor.setBehindDoc(false);
        anchor.setLocked(false);
        anchor.setLayoutInCell(false);
        anchor.setAllowOverlap(true);
        anchor.setRelativeHeight(251659264);


        anchor.setDistT(0L);
        anchor.setDistB(0L);
        anchor.setDistL(114300L);
        anchor.setDistR(114300L);

        XmlCursor anchorCursor = anchor.newCursor();
        anchorCursor.setAttributeText(new QName("simplePos"), "0");
        anchorCursor.dispose();

        anchor.addNewSimplePos().setX(0);
        anchor.getSimplePos().setY(0);

        CTPosH posH = anchor.addNewPositionH();
        posH.setRelativeFrom(STRelFromH.PAGE);
        posH.setPosOffset(7225000);

        CTPosV posV = anchor.addNewPositionV();
        posV.setRelativeFrom(STRelFromV.PAGE);
        posV.setPosOffset(0);

        anchor.setExtent(inline.getExtent());

        if (inline.isSetEffectExtent()) {
            anchor.setEffectExtent(inline.getEffectExtent());
        } else {
            CTEffectExtent effect = anchor.addNewEffectExtent();
            effect.setL(0);
            effect.setT(0);
            effect.setR(0);
            effect.setB(0);
        }

        anchor.addNewWrapNone();

        anchor.setDocPr(inline.getDocPr());

        if (inline.isSetCNvGraphicFramePr()) {
            anchor.setCNvGraphicFramePr(inline.getCNvGraphicFramePr());
        }

        anchor.setGraphic(inline.getGraphic());

        run.getCTR().getDrawingArray(0).removeInline(0);
    }
}
