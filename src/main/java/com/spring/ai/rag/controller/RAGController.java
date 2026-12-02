package com.spring.ai.rag.controller;

import com.spring.ai.rag.service.RAGService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rag")
public class RAGController {


    private final RAGService ragService;

    public RAGController(RAGService ragService) {
        this.ragService = ragService;
    }

    @GetMapping("/connect")
    public String connectToRAG(@RequestParam String prompt) {
        return ragService.connectToRAG(prompt);
    }
}
