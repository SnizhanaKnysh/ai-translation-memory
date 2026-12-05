ALTER TABLE documents
    ADD CONSTRAINT uk_documents_name_language
        UNIQUE (document_name, language);