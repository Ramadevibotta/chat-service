package com.example.chat.messages.web.dto;

import jakarta.validation.constraints.NotBlank;

public class MessageDtos {
    public record AddMessageReq(@NotBlank String sessionId, @NotBlank String sender,
                                @NotBlank String content, String context) {}
}
