package com.translationmemory.parser;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

public interface DocumentParser {
    String parse(Path path) throws IOException;

    String parse(InputStream inputStream) throws IOException;
}
