package com.softsuave.rag_chatbot_demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;

@Configuration
public class RagConfig {
   @Bean
    public TokenTextSplitter splitter(){
       return new TokenTextSplitter(
               100,
               50,
               5,
               1000,
               true
       );
    }
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
       return   builder.build();
    }
    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }
}
