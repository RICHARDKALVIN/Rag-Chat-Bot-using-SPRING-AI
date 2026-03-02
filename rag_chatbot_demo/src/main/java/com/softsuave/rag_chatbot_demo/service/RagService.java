package com.softsuave.rag_chatbot_demo.service;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RagService {

    public final VectorStore vectorStore;

    public final ChatClient.Builder chatClient;



    public String chat(String prompt){

        SearchRequest request = SearchRequest.builder().query(prompt).topK(4).build();
        List<Document> relaventDocument = vectorStore.similaritySearch(
                request
        );
        String context = relaventDocument.stream()
                .map(Document :: getText)
                .collect(Collectors.joining("\n\n---\n\n"));
        String systemPrompt = """
            You are a helpful assistant. Answer ONLY based on the context below.
            If the answer isn't in the context, say "I don't know".
            
            CONTEXT:
            {context}
            """;

        return chatClient.build()
                .prompt()
                .system(s -> s.text(systemPrompt).param("context", context))
                .user(prompt)
                .call()
                .content();
    }
}
