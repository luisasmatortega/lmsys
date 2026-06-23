package com.taller.gestionaprendizaje.utils;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class SequenceTableBuilder {
    public static void buildTable(XWPFDocument document) {
        // Table has 7 rows (Header, Inicio Header, Inicio Content, Desarrollo Header, Desarrollo Content, Cierre Header, Cierre Content)
        XWPFTable table = document.createTable(7, 4);

        // --- LOCK THE WIDTHS (Fixed Layout) ---
        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) tblPr = table.getCTTbl().addNewTblPr();

        CTTblWidth tblW = tblPr.getTblW() != null ? tblPr.getTblW() : tblPr.addNewTblW();
        tblW.setW(BigInteger.valueOf(11057));
        tblW.setType(STTblWidth.DXA);

        CTTblLayoutType layout = tblPr.getTblLayout() != null ? tblPr.getTblLayout() : tblPr.addNewTblLayout();
        layout.setType(STTblLayoutType.FIXED);

        setTableBorders(table);

        // --- SETUP GRID COLUMN WIDTHS ---
        CTTblGrid tblGrid = table.getCTTbl().addNewTblGrid();
        long[] colWidths = { 5528, 2127, 29, 3373 };
        for (long w : colWidths) {
            tblGrid.addNewGridCol().setW(BigInteger.valueOf(w));
        }

        // ROW 0: SECUENCIA DIDÁCTICA Header
        XWPFTableRow row0 = table.getRow(0);
        row0.setHeight(340);
        formatCell(row0.getCell(0), "SECUENCIA DIDÁCTICA", "C6D9F1", "000000", true, 11, 4, ParagraphAlignment.LEFT, "Overlock");
        for (int i = 3; i >= 1; --i) row0.removeCell(i);

        // ROW 1: INICIO Header
        XWPFTableRow row1 = table.getRow(1);
        row1.setHeight(340);
        formatCell(row1.getCell(0), "INICIO", "002060", "FFFFFF", true, 16, 3, ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row1.getCell(1), "Tiempo aproximado (10´)", "002060", "FFFFFF", false, 10, 1, ParagraphAlignment.CENTER, "Overlock");
        row1.removeCell(3); row1.removeCell(2);

        // ROW 2: INICIO Content (Large Block)
        XWPFTableRow row2 = table.getRow(2);
        XWPFTableCell inicioContent = row2.getCell(0);
        formatCell(inicioContent, null, null, "000000", false, 11, 4, ParagraphAlignment.BOTH, "Overlock");
        fillInicioContent(inicioContent);
        for (int i = 3; i >= 1; --i) row2.removeCell(i);

        // ROW 3: DESARROLLO Header
        XWPFTableRow row3 = table.getRow(3);
        row3.setHeight(340);
        formatCell(row3.getCell(0), "DESARROLLO", "002060", "FFFFFF", true, 16, 2, ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row3.getCell(1), "Tiempo aproximado (30´)", "002060", "FFFFFF", false, 10, 2, ParagraphAlignment.CENTER, "Overlock");
        row3.removeCell(3); row3.removeCell(2);

        // ROW 4: DESARROLLO Content
        XWPFTableRow row4 = table.getRow(4);
        XWPFTableCell desContent = row4.getCell(0);
        formatCell(desContent, null, null, "000000", false, 11, 4, ParagraphAlignment.BOTH, "Overlock");
        fillDesarrolloContent(desContent);
        for (int i = 3; i >= 1; --i) row4.removeCell(i);

        // ROW 5: CIERRE Header
        XWPFTableRow row5 = table.getRow(5);
        row5.setHeight(130);
        formatCell(row5.getCell(0), "CIERRE", "002060", "FFFFFF", true, 16, 1, ParagraphAlignment.CENTER, "Eras Bold ITC");
        formatCell(row5.getCell(1), "Tiempo aproximado (5´)", "002060", "FFFFFF", false, 10, 3, ParagraphAlignment.BOTH, "Overlock");
        for (int i = 3; i >= 2; --i) row5.removeCell(i);

        // ROW 6: CIERRE Content
        XWPFTableRow row6 = table.getRow(6);
        XWPFTableCell cierreContent = row6.getCell(0);
        formatCell(cierreContent, null, null, "000000", false, 11, 4, ParagraphAlignment.BOTH, "Overlock");
        fillCierreContent(cierreContent);
        for (int i = 3; i >= 1; --i) row6.removeCell(i);
    }

    private static void fillInicioContent(XWPFTableCell cell) {
        addPara(cell, "El docente da la bienvenida a todos los estudiantes, realiza su presentación personal y brinda algunas recomendaciones generales sobre el área. (hidratación, presentación, higiene, cuidado de los rayos UV)", 11, true);
        addPara(cell, "", 3, false); // Small spacer
        addPara(cell, "Se menciona la importancia de generar y respetar acuerdos o normas de convivencia.", 11, false);
        addPara(cell, "Generar interés y Conflicto Cognitivo: El docente muestra una tarjeta roja y una tarjeta verde. \"En los JEDPA de la IE Santa Isabel, ¿qué es más difícil: controlar el balón o controlar el enojo cuando el árbitro se equivoca?\".", 11, false);
        addPara(cell, "\"A veces, el rival más difícil no está al otro lado de la red, sino en nuestra propia mente. ¿Qué pasa con nuestro cuerpo cuando nos 'quemamos' por una derrota?\".", 11, false);
        addPara(cell, "Saberes Previos: \"¿Alguien ha sentido que el corazón le late a mil por hora antes de un penal o un saque importante? Eso es adrenalina, y hoy aprenderemos a usarla a nuestro favor\".", 11, false);
        addPara(cell, "Activación Corporal: \"El Espejo de las Emociones\": En parejas, uno realiza un movimiento motriz que represente una emoción (ej. saltos explosivos para la alegría, movimientos pesados para la frustración). El compañero debe imitarlo y luego proponer un movimiento de \"calma\" (estiramiento fluido).", 11, false);
    }

    private static void fillDesarrolloContent(XWPFTableCell cell) {
        addPara(cell, "Los estudiantes se organizan y realizan las actividades siguientes:", 11, false);
        addPara(cell, "Mini-partidos de alta intensidad (3 vs 3) con una regla inclusiva:", 11, false);
        addPara(cell, "El Juego de las \"Reglas Injustas\": Durante el juego, el docente cobrará faltas inexistentes o cambiará el puntaje arbitrariamente.", 11, false);
        addPara(cell, "Objetivo: Provocar una respuesta emocional controlada.", 11, false);
        addPara(cell, "Acción: Cuando el conflicto surja, el docente grita \"¡Pausa para el corazón!\". El juego se detiene 30 segundos.", 11, true);
        addPara(cell, "La Técnica del \"Anclaje\": En cada pausa, los equipos deben aplicar una técnica de respiración (cuadrada: inhalar en 4, mantener en 4, exhalar en 4) antes de retomar el juego.", 11, false);
    }

    private static void fillCierreContent(XWPFTableCell cell) {
        addPara(cell, "Para finalizar realizan ejercicios de relajación, respiración, vuelta a la calma", 11, false);
        addPara(cell, "Se trasladan a los servicios higiénicos para el aseo correspondiente ¿Qué prácticas de higiene debemos tomar en cuenta? y posterior retorno al aula", 11, false);
        addPara(cell, "En el aula, reflexionamos sobre la actividad realizada:", 11, false);
        addPara(cell, "\"Si la calma tuviera un color y un sonido, ¿cuál sería el tuyo antes de competir?\".", 11, false);
        addPara(cell, "Transferencia: \"Esta semana, cuando sientan que se estresan por un examen o una discusión en casa, apliquen la 'Pausa para el corazón' y vean qué sucede\".", 11, true);
    }

    private static void addPara(XWPFTableCell cell, String text, int size, boolean isBold) {
        XWPFParagraph p = cell.addParagraph();
        p.setSpacingAfter(0);
        p.setSpacingBefore(0);
        p.setAlignment(ParagraphAlignment.BOTH);
        if (!text.isEmpty()) {
            XWPFRun r = p.createRun();
            r.setText(text);
            r.setFontSize(size);
            r.setBold(isBold);
            r.setFontFamily("Overlock");
        }
    }

    private static void formatCell(XWPFTableCell cell, String text, String bgColor, String textColor,
                                   boolean isBold, int fontSize, int span, ParagraphAlignment align, String font) {
        CTTcPr ctPr = cell.getCTTc().getTcPr();
        if (ctPr == null) ctPr = cell.getCTTc().addNewTcPr();

        if (bgColor != null) {
            CTShd shd = ctPr.isSetShd() ? ctPr.getShd() : ctPr.addNewShd();
            shd.setVal(STShd.CLEAR);
            shd.setFill(bgColor);
        }

        if (span > 1) {
            CTDecimalNumber ctSpan = ctPr.getGridSpan();
            if (ctSpan == null) ctSpan = ctPr.addNewGridSpan();
            ctSpan.setVal(BigInteger.valueOf(span));
        }

        CTVerticalJc vAlign = ctPr.getVAlign();
        if (vAlign == null) vAlign = ctPr.addNewVAlign();
        vAlign.setVal(STVerticalJc.CENTER);

        XWPFParagraph p = cell.getParagraphs().get(0);
        p.setSpacingAfter(0);
        if (align != null) p.setAlignment(align);

        if (text != null) {
            XWPFRun r = p.createRun();
            r.setText(text);
            r.setBold(isBold);
            r.setFontSize(fontSize);
            r.setFontFamily(font);
            if (textColor != null) r.setColor(textColor);
        }
    }

    private static void setTableBorders(XWPFTable table) {
        table.setTopBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setBottomBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setLeftBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setRightBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setInsideHBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
        table.setInsideVBorder(XWPFTable.XWPFBorderType.SINGLE, 4, 0, "auto");
    }
}
