package com.translationmemory.service;

import com.github.pemistahl.lingua.api.Language;
import com.translationmemory.entity.Document;
import com.translationmemory.language.DocumentLanguageDetector;
import com.translationmemory.parser.DocxDocumentParser;
import com.translationmemory.repository.DocumentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class SearchService {
    private final EmbeddingService embeddingService;
    private final DocumentLanguageDetector documentLanguageDetector;
    private final DocxDocumentParser docxDocumentParser;
    private final DocumentRepository documentRepository;

    public SearchService(EmbeddingService embeddingService, DocumentLanguageDetector documentLanguageDetector,
                         DocxDocumentParser docxDocumentParser, DocumentRepository documentRepository) {
        this.embeddingService = embeddingService;
        this.documentLanguageDetector = documentLanguageDetector;
        this.docxDocumentParser = docxDocumentParser;
        this.documentRepository = documentRepository;
    }

    public List<Document> searchTranslations(MultipartFile file) throws IOException {
        log.info("Starting processing uploaded file: {}", file.getOriginalFilename());
        String parsedDoc = docxDocumentParser.parse(file.getInputStream());
        log.info("File parsed");
        if (parsedDoc.isBlank()) {
            throw new IllegalArgumentException("Document is empty");
        }
        Language actualLanguage = documentLanguageDetector.detectLanguage(parsedDoc);
        if (actualLanguage == Language.UNKNOWN) {
            throw new IllegalArgumentException("Document language could not be detected");
        }
        log.info("Document language identified: {}", actualLanguage);
        Language targetLanguage = getTargetLanguage(actualLanguage);
        log.info("Target language for search: {}", targetLanguage);

        log.info("Generating embedding for file: {}", file.getOriginalFilename());
        float[] embedding = embeddingService.getEmbedding(parsedDoc);
        log.info("Embedding generated for file: {}. Size: {}",
                file.getOriginalFilename(), embedding.length);
        String vectorString = Arrays.toString(embedding);



        List<Object[]> results = documentRepository.findSimilarDocumentsWithDistance(
                vectorString, targetLanguage.name());

        results.forEach(row ->
                log.info("Document: {}, cosine distance: {}", row[0], row[1]));

        return documentRepository.findSimilarDocuments(vectorString, targetLanguage.name(), 0.35);
    }

    private Language getTargetLanguage(Language incomingLanguage) {
        if (incomingLanguage == Language.UKRAINIAN) {
            return Language.ENGLISH;
        } else  {
            return Language.UKRAINIAN;
        }
    }
}
