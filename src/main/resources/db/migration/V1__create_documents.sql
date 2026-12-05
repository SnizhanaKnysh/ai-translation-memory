CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE documents (
                           id BIGSERIAL PRIMARY KEY,
                           document_name VARCHAR(255) NOT NULL,
                           document_path TEXT NOT NULL,
                           language VARCHAR(10) NOT NULL,
                           embedding VECTOR(1536),
                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);