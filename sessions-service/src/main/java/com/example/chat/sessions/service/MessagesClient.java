package com.example.chat.sessions.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MessagesClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final String apiKey;

    public MessagesClient(
            @Value("${chat.messages-base-url}") String baseUrl,
            @Value("${chat.api-key}") String apiKey) {
        this.restTemplate = new RestTemplate();
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    public void deleteBySession(String sessionId) {
        try {
            restTemplate.delete(
                    baseUrl + "/api/messages/by-session/{id}",
                    sessionId
            );
        } catch (Exception e) {
            System.err.println("Failed to delete messages for session " + sessionId + ": " + e.getMessage());
        }
    }
}
