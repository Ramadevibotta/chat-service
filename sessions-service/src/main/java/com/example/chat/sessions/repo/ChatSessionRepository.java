package com.example.chat.sessions.repo;

import com.example.chat.sessions.domain.ChatSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ChatSessionRepository extends ElasticsearchRepository<ChatSession, String> {
    Page<ChatSession> findByUserIdOrderByUpdatedAtDesc(String userId, Pageable pageable);
}
