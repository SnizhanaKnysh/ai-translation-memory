package com.translationmemory.route;

import com.github.pemistahl.lingua.api.Language;
import com.translationmemory.service.DocumentService;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class TranslationFolderConsumer extends RouteBuilder {
    private final DocumentService documentService;

    public TranslationFolderConsumer(DocumentService documentService) {
        this.documentService = documentService;
    }

    @Value( "${app.translations.path}")
    private String folderPath;

    @Override
    public void configure() throws Exception {

        onException(IOException.class).log("Error reported: ${exception.message} while processing file: ${header.CamelFileName}");
        onException(IllegalArgumentException.class).log("Error reported: ${exception.message} while processing file: ${header.CamelFileName}");

        from("file:" + folderPath + "/UA?include=(?!~\\\\$).*\\\\.docx&idempotent=true&noop=true&readLock=changed&readLockCheckInterval=1000&readLockTimeout=5000&moveFailed=.error")
                .log("UA File detected:: ${header.CamelFileName}")
                .process(exchange -> {
                    String filePath = exchange.getIn().getHeader("CamelFileAbsolutePath", String.class);
                    String fileName = exchange.getIn().getHeader("CamelFileNameOnly", String.class);
                    documentService.processDocument(filePath, fileName, Language.UKRAINIAN);
                })
                .log("Processing complete UA file: ${header.CamelFileName}");

        from("file:" + folderPath + "/EN?include=(?!~\\\\$).*\\\\.docx&idempotent=true&noop=true&readLock=changed&readLockCheckInterval=1000&readLockTimeout=5000&moveFailed=.error")
                .log("EN File detected:: ${header.CamelFileName}")
                .process(exchange -> {
                    String filePath = exchange.getIn().getHeader("CamelFileAbsolutePath", String.class);
                    String fileName = exchange.getIn().getHeader("CamelFileNameOnly", String.class);
                    documentService.processDocument(filePath, fileName, Language.ENGLISH);
                })
                .log("Processing complete EN file: ${header.CamelFileName}");

        from("file:" + folderPath + "/DE?include=(?!~\\\\$).*\\\\.docx&idempotent=true&noop=true&readLock=changed&readLockCheckInterval=1000&readLockTimeout=5000&moveFailed=.error")
                .log("DE File detected:: ${header.CamelFileName}")
                .process(exchange -> {
                    String filePath = exchange.getIn().getHeader("CamelFileAbsolutePath", String.class);
                    String fileName = exchange.getIn().getHeader("CamelFileNameOnly", String.class);
                    documentService.processDocument(filePath, fileName, Language.GERMAN);
                })
                .log("Processing complete DE file: ${header.CamelFileName}");

    }
}
