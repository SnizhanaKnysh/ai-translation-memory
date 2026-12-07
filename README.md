# AI Translation Memory

AI-powered multilingual document retrieval application designed to help translators find semantically similar documents in their translation archives.

The application helps identify previously translated documents that can be reused as references or templates for new translation tasks.

## Implemented Features

- Automatic DOCX file detection using Apache Camel.
- Automatic text extraction from DOCX documents using Apache POI.
- Language detection for English, Ukrainian, and German.
- Document language validation against the source folder.
- Semantic embedding generation using OpenAI text-embedding-3-large.
- Storage of document metadata and vector embeddings in PostgreSQL with pgvector.
- Semantic similarity search using cosine distance.
- Retrieval of the most relevant documents from the translation archive.
- File processing logging and error handling.
- Automatic file organization after processing:
  - Successfully processed files are moved to the saved folder. 
  - Failed files are moved to the error folder.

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


## Planned Improvements 
- Evaluate retrieval quality on a larger collection of real-world documents.
- Improve ranking to identify documents that can serve as reusable templates, not only exact translations.
- Explore chunk-based retrieval if document-level embeddings prove insufficient.
- Add PDF document support.