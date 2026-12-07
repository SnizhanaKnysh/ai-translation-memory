package com.translationmemory.repository;

import com.translationmemory.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    @Query(value = """
    SELECT *
    FROM documents
    WHERE language = :language
      AND embedding <=> CAST(:embedding AS vector) <= :maxDistance
    ORDER BY embedding <=> CAST(:embedding AS vector)
    LIMIT 5
    """, nativeQuery = true)
    List<Document> findSimilarDocuments(
            @Param("embedding") String embedding,
            @Param("language") String language,
            @Param("maxDistance") double maxDistance
    );

    @Query(value = """
    SELECT document_name,
           embedding <=> CAST(:embedding AS vector) AS distance
    FROM documents
    WHERE language = :language
    ORDER BY distance
    LIMIT 5
    """, nativeQuery = true)
    List<Object[]> findSimilarDocumentsWithDistance(
            @Param("embedding") String embedding,
            @Param("language") String language
    );

    boolean existsByDocumentNameAndLanguage(String documentName, String language);
}
