package com.spring.ai.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.qdrant.QdrantVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RAGService {

    @Value("classpath:prompts/rag-system-template.st")
    private Resource ragSystemPromptTemplate;

    private final ChatClient ollamaChatClient;
    private final VectorStore vectorStore;

    public RAGService(@Qualifier("lamaChatClient") ChatClient ollamaChatClient, QdrantVectorStore qdrantVectorStore) {
        this.ollamaChatClient = ollamaChatClient;
        this.vectorStore = qdrantVectorStore;
    }

    public String connectToRAG(String prompt) {
        // Implement the logic to connect to RAG using the provided query

        SearchRequest  searchRequest = SearchRequest.builder()
                .query(prompt)
                .topK(5) // Number of relevant documents to retrieve
                .similarityThreshold(0.7) // Similarity threshold for filtering results
                .build();

        List<String> relevantDocuments = vectorStore.
                similaritySearch(searchRequest)
                .stream()
        .map(Document::getText).toList();

        String response = ollamaChatClient.prompt()
                .system(promptSystemSpec -> promptSystemSpec.text(ragSystemPromptTemplate).param("documents", relevantDocuments))
                .user(prompt)
                .call()
                .content();

        return response;
    }
}
