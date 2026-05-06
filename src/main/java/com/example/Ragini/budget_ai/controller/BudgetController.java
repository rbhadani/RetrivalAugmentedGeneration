package com.example.Ragini.budget_ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BudgetController {
   @Autowired
   ChatClient chatClient;

    public BudgetController(ChatClient.Builder chatClient, SimpleVectorStore vectorStore) {
        this.chatClient = chatClient
                .defaultAdvisors(new QuestionAnswerAdvisor(vectorStore,new SearchRequest())).build();
    }

    @GetMapping("/budget")
    public String budgetQnA(@RequestParam(value = "message",defaultValue = "What is the highlight of budget 2025-26")String message){
        return chatClient
                .prompt()
                .user(message)
                .call()
                .content();
    }
}
