package org.example.codereview.controller;

import lombok.RequiredArgsConstructor;
import org.example.codereview.dto.ChatMessageRequest;
import org.example.codereview.dto.ChatMessageResponse;
import org.example.codereview.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/chat")
public class ChatController {
    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<ChatMessageResponse> chat(@RequestBody ChatMessageRequest chatMessageRequest){
        ChatMessageResponse response = chatService.chat(chatMessageRequest);
        return ResponseEntity.ok(response);

    }
}
