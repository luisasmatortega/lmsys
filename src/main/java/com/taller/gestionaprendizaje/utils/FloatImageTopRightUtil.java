package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.xmlbeans.XmlCursor;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.*;

import javax.xml.namespace.QName;

public class FloatImageTopRightUtil {
    public static void makePictureFloatTopRight(XWPFRun run, int widthEmu, int heightEmu){
        // 1. Get the inline element created by POI
        CTInline inline = run.getCTR().getDrawingArray(0).getInlineArray(0);

        // 2. Create the standalone anchor layout container
        CTAnchor anchor =
                run.getCTR().getDrawingArray(0).addNewAnchor();

        // 3. Assign structural layout attributes
        anchor.setBehindDoc(false);
        anchor.setLocked(false);
        anchor.setLayoutInCell(false);
        anchor.setAllowOverlap(true);
        anchor.setRelativeHeight(251659264);

        // Required distance attributes for Word schema
        anchor.setDistT(0L);
        anchor.setDistB(0L);
        anchor.setDistL(114300L);
        anchor.setDistR(114300L);

        // Inject simplePos="0" attribute directly to satisfy Word
        XmlCursor anchorCursor = anchor.newCursor();
        anchorCursor.setAttributeText(new QName("simplePos"), "0");
        anchorCursor.dispose();

        // =======================================================
        // 🔥 STRICT XML SCHEMA ORDERING 🔥
        // Word rejects the file if elements are added in the wrong order.
        // =======================================================

        // 1st Element: simplePos (Mandatory coordinates)
        anchor.addNewSimplePos().setX(0);
        anchor.getSimplePos().setY(0);

        CTPosH posH = anchor.addNewPositionH();
        posH.setRelativeFrom(STRelFromH.PAGE);
        // Decrease this number to move it LEFT, Increase to move it RIGHT
        // 7 772 400
        posH.setPosOffset(7225000);

        // 3rd Element: positionV (Absolute Y coordinate)
        CTPosV posV = anchor.addNewPositionV();
        posV.setRelativeFrom(STRelFromV.PAGE);
        // Increase this number to move it DOWN, Decrease to move it UP
        posV.setPosOffset(0);

        // 4th Element: extent (Copy exact size from inline)
        anchor.setExtent(inline.getExtent());

        // 5th Element: effectExtent
        if (inline.isSetEffectExtent()) {
            anchor.setEffectExtent(inline.getEffectExtent());
        } else {
            CTEffectExtent effect = anchor.addNewEffectExtent();
            effect.setL(0);
            effect.setT(0);
            effect.setR(0);
            effect.setB(0);
        }

        // 6th Element: wrap type (Wrap None means floating)
        anchor.addNewWrapNone();

        // 7th Element: docPr (Document Properties)
        anchor.setDocPr(inline.getDocPr());

        // 8th Element: cNvGraphicFramePr (Frame properties, if they exist)
        if (inline.isSetCNvGraphicFramePr()) {
            anchor.setCNvGraphicFramePr(inline.getCNvGraphicFramePr());
        }

        // 9th Element: graphic (The actual image payload!)
        anchor.setGraphic(inline.getGraphic());

        // =======================================================
        // Finally, remove the original inline node now that everything is safely in the floating anchor
        run.getCTR().getDrawingArray(0).removeInline(0);
    }
}
