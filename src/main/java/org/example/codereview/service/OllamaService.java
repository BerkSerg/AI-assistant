package org.example.codereview.service;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.example.codereview.dto.ChatMessage;
import org.example.codereview.dto.UserChatRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Log
public class OllamaService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${ollama.model7b}")
    private String model;

    @Value("${ollama.url}")
    private String ollamaUrl;

    @Value("${ollama.chatUrl}")
    private String ollamaChatUrl;

    public String generate(String prompt){
        GenerateRequest request = new GenerateRequest();
        request.model = model;
        request.prompt = prompt;
        request.stream = false;

        GenerateResponse response = restTemplate.postForObject(ollamaUrl, request, GenerateResponse.class);
        return (response != null) ? response.response : "no response from AI";

    }

    public String chat(UserChatRequest userChatRequest){
        ChatRequest request = new ChatRequest();
        request.model = model;
        request.messages = userChatRequest.getMessages();
        request.stream = false;
        ChatResponse response = restTemplate.postForObject(ollamaChatUrl, request, ChatResponse.class);

        return (response != null) ? response.message.getContent() : "no response from AI";
    }

    @Data
    static class GenerateRequest{
        public String model;
        public String prompt;
        public boolean stream;
    }

    @Data
    static class GenerateResponse{
        @JsonProperty
        public String response;
    }


    static class ChatRequest{
        public String model;
        public ChatMessage[] messages;
        public boolean stream;
    }

    @Data
    static class ChatResponse{
        @JsonProperty
        public ChatMessage message;
    }

}
