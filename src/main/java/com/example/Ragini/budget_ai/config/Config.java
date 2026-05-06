package com.example.Ragini.budget_ai.config;

import org.springframework.ai.document.Document;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Value;

import java.io.File;
import java.util.List;

import static ch.qos.logback.classic.spi.ThrowableProxyVO.build;

@Configuration // creating this class to add configuration for my vector store
public class Config {

    @Value("classpath:/budget.txt")
    private Resource budget;//reference of budget speech

    @Bean
    SimpleVectorStore simpleVectorStore(OpenAiApi.EmbeddingModel embeddingModel){
        SimpleVectorStore simpleVectorStore =  SimpleVectorStore.builder().getEmbeddingModel()
                                            .getEmbeddingModel(embeddingModel))
                .build();

        File vectorStoreFile = new File("/Users/raginibhadani/Downloads/budget-ai/src/main/resources/vector_store.json");

        if(vectorStoreFile.exists()){
            System.out.println("Loaded vector store file");
            simpleVectorStore.load(vectorStoreFile);
        }
        else{
            System.out.println("create vector store file");
            TextReader textReader = new TextReader(budget);
            textReader.getCustomMetadata().put("filename","budget.txt");

            List<Document> documents = textReader.get();

            TextSplitter textSplitter = new TokenTextSplitter();

            List<Document> documents1 = textSplitter.apply(documents);
            simpleVectorStore.add(documents1);
            simpleVectorStore.save(vectorStoreFile);


        }
        return simpleVectorStore;
    }
//embed text data , we are using simple json based vector store
}
//inject x

//internally converts all data into numerical value which can be used fro semantic serach,filteringetc

//file->documents->split ->chunks->embeddings->store in file