package org.example.codereview.dto;

import lombok.Data;

@Data
public class UserChatRequest {
    private ChatMessage[] messages;

}
