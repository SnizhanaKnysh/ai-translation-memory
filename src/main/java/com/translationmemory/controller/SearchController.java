package com.translationmemory.controller;

import com.translationmemory.entity.Document;
import com.translationmemory.service.SearchService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ui.Model;

import java.io.IOException;
import java.util.List;

@Slf4j
@Controller
public class SearchController {
    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/")
    public String search() {
       return "search";
    }

    @PostMapping("/search")
    public String search(@RequestParam("file") MultipartFile file, Model model) throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("Uploaded file is empty");
        }

        log.info("Received file: {}", file.getOriginalFilename());
        List<Document> documents = searchService.searchTranslations(file);

        model.addAttribute("documents", documents);

        return "search";
    }
}
