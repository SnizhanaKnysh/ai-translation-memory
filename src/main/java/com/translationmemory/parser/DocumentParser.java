package com.translationmemory.parser;

import java.io.IOException;
import java.nio.file.Path;

public interface DocumentParser {
    String parse(Path path) throws IOException;
}
