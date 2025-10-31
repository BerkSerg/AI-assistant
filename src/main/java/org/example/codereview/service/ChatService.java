package org.example.codereview.service;

import lombok.RequiredArgsConstructor;
import org.example.codereview.dto.ChatMessage;
import org.example.codereview.dto.ChatMessageRequest;
import org.example.codereview.dto.ChatMessageResponse;
import org.example.codereview.dto.UserChatRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final OllamaService ollamaService;

    public ChatMessageResponse chat(ChatMessageRequest request){
        UserChatRequest userChatRequest = new UserChatRequest();
        ChatMessage[] messages = new ChatMessage[1];
        messages[0] = new ChatMessage("user", request.getMessage());

        userChatRequest.setMessages(messages);

        ChatMessageResponse response = new ChatMessageResponse();
        String answer = ollamaService.chat(userChatRequest);
        response.setAnswer(answer);

        return response;
    }


}
