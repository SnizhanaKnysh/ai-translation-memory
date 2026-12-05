package com.translationmemory.service;

import com.github.pemistahl.lingua.api.Language;
import com.translationmemory.entity.Document;
import com.translationmemory.language.DocumentLanguageDetector;
import com.translationmemory.parser.DocxDocumentParser;
import com.translationmemory.repository.DocumentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
@Slf4j
@Service
public class DocumentService {
    private final DocumentRepository documentRepository;
    private final EmbeddingService embeddingService;
    private final DocumentLanguageDetector documentLanguageDetector;
    private final DocxDocumentParser docxDocumentParser;

    public DocumentService(DocumentRepository documentRepository, EmbeddingService embeddingService,
                           DocumentLanguageDetector documentLanguageDetector,
                           DocxDocumentParser docxDocumentParser) {
        this.documentRepository = documentRepository;
        this.embeddingService = embeddingService;
        this.documentLanguageDetector = documentLanguageDetector;
        this.docxDocumentParser = docxDocumentParser;
    }

    public void processDocument(String filePath, String fileName, Language expectedLanguage) throws IOException {
       log.info("Processing document: {}", fileName);
        String parsedDoc = docxDocumentParser.parse(Path.of(filePath));

        if (parsedDoc.isBlank()) {
            throw new IllegalArgumentException("Document is empty");
        }

        Language actualLanguage = documentLanguageDetector.detectLanguage(parsedDoc);
        log.info("Document language identified: {}", actualLanguage);

        if (actualLanguage == Language.UNKNOWN) {
            throw new IllegalArgumentException("Document language could not be detected");
        }

        if (!actualLanguage.equals(expectedLanguage)) {
            throw new IllegalArgumentException("Document language is not equal to expected language");
        } else {

            if(checkDuplicates(fileName, actualLanguage.toString())) {
                log.warn("Document already exists. Skipping: {}", fileName);
                return;
            }
            log.info("Generating embedding");
            float[] embedding = embeddingService.getEmbedding(parsedDoc);
            log.info("Embedding generated. Size: {}", embedding.length);
            Document document = shapeDocument(filePath, fileName, actualLanguage, embedding);
            documentRepository.save(document);
            log.info("Document saved to database");

        }

    }
    private boolean checkDuplicates(String documentName, String language) {
        return documentRepository.existsByDocumentNameAndLanguage(documentName, language);
    }

    private Document shapeDocument(String filePath, String fileName, Language language, float[] embedding) {
        Document document = new Document();
        document.setDocumentName(fileName);
        document.setDocumentPath(filePath);
        document.setLanguage(language.toString());
        document.setEmbedding(embedding);
        document.setCreatedAt(LocalDateTime.now());

        return document;
    }


}
