package com.example.chat.messages.domain;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.Instant;

@Document(indexName = "messages")
@Data
@Builder
@RequiredArgsConstructor
@AllArgsConstructor
public class ChatMessage {

    @Id
    private String id;

    @Field(type = FieldType.Keyword)
    private String sessionId;

    private String sender;
    private String content;
    private String context;
    private Instant createdAt = Instant.now();

    public ChatMessage(String sessionId, String sender, String content, String context) {
        this.sessionId = sessionId;
        this.sender = sender;
        this.content = content;
        this.context = context;
        this.createdAt = Instant.now();
    }


}
