package com.example.rag.controller;

import com.example.rag.dto.OllamaEmbeddingResponse;
import com.example.rag.service.OllamaEmbeddingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/embedding")
public class EmbeddingController {

    private final OllamaEmbeddingService embeddingService;

    public EmbeddingController(OllamaEmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @PostMapping
    public OllamaEmbeddingResponse generateEmbedding(
            @RequestBody String text) {
        return embeddingService.generateEmbedding(text);
    }
}
