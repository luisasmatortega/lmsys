package com.taller.gestionaprendizaje.exports.word.services;

import com.taller.gestionaprendizaje.exceptions.WordGenerationException;
import com.taller.gestionaprendizaje.exports.word.dto.LessonPlanExportDTO;
import com.taller.gestionaprendizaje.exports.word.sections.WordDocumentSection;
import com.taller.gestionaprendizaje.exports.word.support.DocumentLayoutUtil;
import com.taller.gestionaprendizaje.exports.word.support.HeaderFooterBuilder;
import com.taller.gestionaprendizaje.exports.word.support.WordSpacingUtil;
import lombok.RequiredArgsConstructor;
import org.apache.poi.wp.usermodel.HeaderFooterType;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFHeader;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WordDocumentGenerator {

    private final List<WordDocumentSection> sections;
    private final LessonPlanDataFetcher lessonPlanDataFetcher;

    public byte[] generateTemplate(Long lessonPlanId)
    {
        try(
                XWPFDocument document = new XWPFDocument();
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream()
        ){
            configureDocument(document);

            LessonPlanExportDTO lessonPlanExportDTO = lessonPlanDataFetcher.getExportData(lessonPlanId);

            renderSections(document, lessonPlanExportDTO);

            document.write(outputStream);

            return outputStream.toByteArray();
        } catch (Exception e){
            throw new WordGenerationException("Could not generate Word skeleton document", e);
        }

    }

    private void renderSections(XWPFDocument document, LessonPlanExportDTO dto) {

        for (WordDocumentSection section : sections) {
            section.render(document, dto);

            WordSpacingUtil.addSmallSpace(document);
        }
    }

    private void configureDocument(XWPFDocument document) throws Exception {
        DocumentLayoutUtil.applyStandardLetterSizeAndMargins(document);

        XWPFHeader firstPageHeader = document.createHeader(HeaderFooterType.FIRST);
        HeaderFooterBuilder.buildHeader(firstPageHeader);
    }
}
