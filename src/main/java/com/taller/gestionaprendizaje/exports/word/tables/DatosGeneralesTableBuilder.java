package com.taller.gestionaprendizaje.exports.word.tables;

import com.taller.gestionaprendizaje.dtos.responses.LPBasicInfoCreateResponseDTO;
import com.taller.gestionaprendizaje.dtos.responses.SchoolContextCreateResponseDTO;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyle;
import com.taller.gestionaprendizaje.exports.word.styling.WordCellStyleBuilder;
import com.taller.gestionaprendizaje.exports.word.styling.WordColours;
import com.taller.gestionaprendizaje.exports.word.styling.WordFonts;
import com.taller.gestionaprendizaje.exports.word.support.WordCellUtil;
import com.taller.gestionaprendizaje.exports.word.support.WordTableUtil;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import java.time.format.DateTimeFormatter;

public class DatosGeneralesTableBuilder {

    private static final long TABLE_WIDTH = 10915;

    private static final long[] COLUMN_WIDTHS = {
            3544, 709, 1701, 1417, 851, 850, 1843
    };

    private static final int ROW_HEIGHT_SECTION_HEADER = 170;
    private static final int ROW_HEIGHT_STANDARD = 283;

    private static final int FONT_SIZE_SECTION_TITLE = 11;
    private static final int FONT_SIZE_SCHOOL_HEADER_ROW = 10;
    private static final int FONT_SIZE_SCHOOL_VALUES_ROW = 10;
    private static final int FONT_SIZE_LESSON_HEADER = 9;
    private static final int FONT_SIZE_LESSON_HEADER_NARROW = 8;
    private static final int FONT_SIZE_LESSON_VALUES_ROW = 10;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private DatosGeneralesTableBuilder() {
    }

    public static void buildTable(XWPFDocument document, LessonPlanExportDTO dto) {
        XWPFTable table = WordTableUtil.createFixedWidthTable(
                document,
                5,
                7,
                TABLE_WIDTH,
                COLUMN_WIDTHS
        );

        buildSectionHeaderRow(table.getRow(0));
        buildSchoolHeaderRow(table.getRow(1));
        buildSchoolValuesRow(table.getRow(2), dto);
        buildLessonHeaderRow(table.getRow(3));
        buildLessonValuesRow(table.getRow(4), dto);
    }

    private static void buildSectionHeaderRow(XWPFTableRow row) {
        row.setHeight(ROW_HEIGHT_SECTION_HEADER);

        WordCellUtil.writeCell(
                row.getCell(0),
                "I. DATOS GENERALES",
                WordCellStyleBuilder.create()
                        .backgroundColor(WordColours.SECTION_BLUE)
                        .textColor(WordColours.BLACK)
                        .bold()
                        .fontSize(FONT_SIZE_SECTION_TITLE)
                        .fontFamily(WordFonts.TIMES_NEW_ROMAN)
                        .alignment(ParagraphAlignment.LEFT)
                        .gridSpan(7)
                        .build()
        );

        removeCells(row, 6, 1);
    }

    private static void buildSchoolHeaderRow(XWPFTableRow row) {
        row.setHeight(ROW_HEIGHT_STANDARD);

        WordCellUtil.writeCell(
                row.getCell(0),
                "UGEL",
                darkHeaderStyle(true, FONT_SIZE_SCHOOL_HEADER_ROW, 1)
        );

        WordCellUtil.writeCell(
                row.getCell(1),
                "I. E.",
                darkHeaderStyle(true, FONT_SIZE_SCHOOL_HEADER_ROW, 3)
        );

        WordCellUtil.writeCell(
                row.getCell(4),
                "DIRECTOR (A)",
                darkHeaderStyle(true, FONT_SIZE_SCHOOL_HEADER_ROW, 3)
        );

        removeCells(row, 6,5);
        removeCells(row,3,2);
    }

    private static void buildSchoolValuesRow(XWPFTableRow row, LessonPlanExportDTO lessonPlanExportDTO) {
        row.setHeight(283);

        SchoolContextCreateResponseDTO contextResponseDTO = lessonPlanExportDTO.schoolContextResponseDTO();

        String ugelStr = contextResponseDTO != null ? String.format("%02d", contextResponseDTO.ugel()) : "";
        String institutionStr = contextResponseDTO != null ?
                contextResponseDTO.educationalInstitution() : "";
        String headTeacher = contextResponseDTO != null ?
                contextResponseDTO.headteacher() : "";

        WordCellUtil.writeCell(row.getCell(0),ugelStr,valueStyle(FONT_SIZE_SCHOOL_VALUES_ROW, 1));

        WordCellUtil.writeCell(
                row.getCell(1),
                institutionStr,
                valueStyle(FONT_SIZE_SCHOOL_VALUES_ROW, 3)
        );

        WordCellUtil.writeCell(
                row.getCell(4),
                headTeacher,
                valueStyle(FONT_SIZE_SCHOOL_VALUES_ROW, 3)
        );

        removeCells(row, 6,5);
        removeCells(row,3,2);
    }

    private static void buildLessonHeaderRow(XWPFTableRow row) {
        row.setHeight(283);

        WordCellUtil.writeCell(row.getCell(0), "DOCENTE", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER, 1));
        WordCellUtil.writeCell(row.getCell(1), "CICLO", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER, 1));
        WordCellUtil.writeCell(row.getCell(2), "GRADO/SECCIÓN", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER_NARROW, 1));
        WordCellUtil.writeCell(row.getCell(3), "UNIDAD ", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER, 1));
        WordCellUtil.writeCell(row.getCell(4), "SESIÓN ", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER, 1));
        WordCellUtil.writeCell(row.getCell(5), "HORAS", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER, 1));
        WordCellUtil.writeCell(row.getCell(6), "FECHA", darkHeaderStyle(true, FONT_SIZE_LESSON_HEADER, 1));
    }

    private static void buildLessonValuesRow(XWPFTableRow row, LessonPlanExportDTO dto) {
        row.setHeight(ROW_HEIGHT_STANDARD);

        SchoolContextCreateResponseDTO context = dto.schoolContextResponseDTO();
        LPBasicInfoCreateResponseDTO info = dto.basicInfoResponseDTO();

        String teacherName = context != null ? context.teacher() : "";
        int cycleValue = info != null ? info.lessonPlanCycle() : 0;
        String gradoSeccion = info != null ? info.yearGroup() + "° " + info.classForm() : "";
        String unidadStr = info != null ? String.valueOf(info.unit()) : "";
        String sesionStr = info != null ? String.valueOf(info.lessonNumber()) : "";
        String horasStr = info != null ? info.hours() + " hp" : "";
        String formattedDate = (info != null && info.lessonPlanDate() != null) ? info.lessonPlanDate().format(DATE_FORMATTER) : "";

        WordCellUtil.writeCell(row.getCell(0), teacherName, valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
        WordCellUtil.writeCell(row.getCell(1), RomanNumerals.toRoman(cycleValue), valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
        WordCellUtil.writeCell(row.getCell(2), gradoSeccion, valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
        WordCellUtil.writeCell(row.getCell(3), unidadStr, valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
        WordCellUtil.writeCell(row.getCell(4), sesionStr, valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
        WordCellUtil.writeCell(row.getCell(5), horasStr, valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
        WordCellUtil.writeCell(row.getCell(6), formattedDate, valueStyle(FONT_SIZE_LESSON_VALUES_ROW, 1));
    }

    private static WordCellStyle darkHeaderStyle(boolean bold, int fontSize, int gridSpan) {
        WordCellStyleBuilder cellStyleBuilder = WordCellStyleBuilder.create()
                .backgroundColor(WordColours.DARK_BLUE)
                .textColor(WordColours.WHITE)
                .fontSize(fontSize)
                .fontFamily(WordFonts.TIMES_NEW_ROMAN)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(gridSpan);

        if (bold) {
            cellStyleBuilder.bold();
        }

        return cellStyleBuilder.build();
    }

    private static WordCellStyle valueStyle(int fontSize, int gridSpan) {
        return WordCellStyleBuilder.create()
                .backgroundColor(WordColours.WHITE)
                .textColor(WordColours.BLACK)
                .fontSize(fontSize)
                .fontFamily(WordFonts.TIMES_NEW_ROMAN)
                .alignment(ParagraphAlignment.CENTER)
                .gridSpan(gridSpan)
                .build();
    }

    private static void removeCells(XWPFTableRow row, int fromInclusive, int toInclusive) {
        for (int i = fromInclusive; i >= toInclusive; i--) {
            row.removeCell(i);
        }
    }

    private static class RomanNumerals{
        private static final String[] romanNumeralsArray = {
                "", "I", "II", "III", "IV", "V", "VI", "VII", "VIII"
        };

        public static String toRoman(int num){
            if(num < 1 || num > 8) return String.valueOf(num);

            return romanNumeralsArray[num];
        }
    }
}
