# AI Translation Memory

AI-powered multilingual document processing application designed to help translators find semantically similar documents in their translation archives.

## Implemented Features

- Automatic DOCX file detection using Apache Camel.
- Text extraction from DOCX documents.
- Language detection for English, Ukrainian, and German.
- Document language validation against the source folder.
- Text embedding generation using OpenAI `text-embedding-3-small`.
- Storage of document metadata and vector embeddings in PostgreSQL with pgvector.
- File processing logging and error handling.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 4.2
- **AI Integration:** Spring AI, OpenAI Embeddings API
- **Integration:** Apache Camel
- **Document Processing:** Apache POI
- **Language Detection:** Lingua
- **Database:** PostgreSQL, pgvector
- **ORM:** Spring Data JPA, Hibernate
- **Database Migrations:** Flyway
- **Build Tool:** Maven
- **Containerization:** Docker