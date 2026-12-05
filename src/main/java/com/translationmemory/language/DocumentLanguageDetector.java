package com.translationmemory.language;

import com.github.pemistahl.lingua.api.Language;
import com.github.pemistahl.lingua.api.LanguageDetector;
import com.github.pemistahl.lingua.api.LanguageDetectorBuilder;
import org.springframework.stereotype.Component;

@Component
public class DocumentLanguageDetector {
    private final LanguageDetector languageDetector = LanguageDetectorBuilder
            .fromLanguages(Language.UKRAINIAN, Language.ENGLISH, Language.GERMAN)
            .build();

    public Language detectLanguage(String text){
        return languageDetector.detectLanguageOf(text);
    }
}
