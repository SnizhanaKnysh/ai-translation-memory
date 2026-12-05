package com.translationmemory.parser;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.springframework.stereotype.Component;
@Slf4j
@Component
public class DocxDocumentParser implements DocumentParser{

    @Override
    public String parse(Path path) throws IOException {
        log.info("Parsing docx file: {}", path);
        try (InputStream inputStream = Files.newInputStream(path);
        ) {
            return extractText(inputStream);
        }
    }

    @Override
    public String parse(InputStream inputStream) throws IOException {
        try(InputStream is = inputStream) {
            return extractText(is);
        }
    }

    private String extractText(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try(XWPFDocument document = new XWPFDocument(inputStream))
        {
            List<XWPFParagraph> paragraphs = document.getParagraphs();
            for (XWPFParagraph paragraph : paragraphs) {
                sb.append(paragraph.getText()).append("\n");
            }
        }
        log.info("Parsing docx file finished. Extracted {} characters", sb.length());

        return sb.toString();
    }
}
