package com.example.chat.sessions.domain;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@Document(indexName = "chat-sessions")
public class ChatSession {
    @Id
    private String id;
    private String userId;
    private String title;
    private boolean favorite;
    private Instant createdAt;
    private Instant updatedAt;

    public ChatSession(String s, String s1) {
    }
}
