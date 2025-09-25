package com.example.chat.sessions;

import com.example.chat.sessions.domain.ChatSession;
import com.example.chat.sessions.repo.ChatSessionRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class SessionServiceTests {

    @Test
    void repositoryPaging() {
        var repo = Mockito.mock(ChatSessionRepository.class);
        var page = new PageImpl<>(List.of(new ChatSession("u1","t1")), PageRequest.of(0,20), 1);
        Mockito.when(repo.findByUserIdOrderByUpdatedAtDesc(Mockito.anyString(), Mockito.any())).thenReturn(page);
        assertThat(repo.findByUserIdOrderByUpdatedAtDesc("u1", PageRequest.of(0,20)).getTotalElements()).isEqualTo(1);
    }
}
