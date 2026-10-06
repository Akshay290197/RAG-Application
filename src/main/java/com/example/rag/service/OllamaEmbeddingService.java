package com.example.rag.service;

import com.example.rag.dto.OllamaEmbeddingRequest;
import com.example.rag.dto.OllamaEmbeddingResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OllamaEmbeddingService {
    private final RestClient restClient;

    public OllamaEmbeddingService(@Value("${ollama.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public OllamaEmbeddingResponse generateEmbedding(String text) {

        OllamaEmbeddingRequest request =
                new OllamaEmbeddingRequest(
                        "nomic-embed-text",
                        text
                );

        return restClient.post()
                .uri("/api/embeddings")
                .body(request)
                .retrieve()
                .body(OllamaEmbeddingResponse.class);
    }
}
