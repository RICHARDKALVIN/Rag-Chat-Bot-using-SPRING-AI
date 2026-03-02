package com.softsuave.rag_chatbot_demo.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class IngestionService {

    private final TokenTextSplitter splitter;
    private final VectorStore vectorStore;

    public void  ingest(String path){
        TikaDocumentReader reader = new TikaDocumentReader(path);
        List<Document>  doc = reader.get();

        List<Document> chunks = splitter.apply(doc);

        vectorStore.add(chunks);
        log.info("Chunk generated {}",chunks.size());

    }
}
