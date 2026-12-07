ALTER TABLE documents
ALTER COLUMN embedding TYPE vector(3072)
USING NULL::vector(3072);