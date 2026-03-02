package com.softsuave.rag_chatbot_demo.controller;

import com.softsuave.rag_chatbot_demo.service.IngestionService;
import com.softsuave.rag_chatbot_demo.service.RagService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ChatController {
    private final RagService ragService;
    private final IngestionService ingestionService;

    @GetMapping("/ingest")
    public ResponseEntity<String> ingest(@RequestParam String filePath) {
        ingestionService.ingest(filePath);
        return ResponseEntity.ok("Ingestion complete");
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String promptQuestion) {
        String answer = ragService.chat(promptQuestion);
        return ResponseEntity.ok(answer);
    }
}
