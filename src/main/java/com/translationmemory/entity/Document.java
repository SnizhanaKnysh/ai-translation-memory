package com.translationmemory.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Array;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "documents")
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "document_name", nullable = false)
    private String documentName;
    @Column(name = "document_path", nullable = false)
    private String documentPath;
    @Column(name = "language", nullable = false)
    private String language;
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    @JdbcTypeCode(SqlTypes.VECTOR)
    @Array(length = 1536)
    private float[] embedding;

}
