package com.example.chat.messages;

import com.example.chat.messages.repo.ChatMessageRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import com.example.chat.messages.domain.ChatMessage;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RepoTests {
    @Test
    void pageRepo() {
        var repo = Mockito.mock(ChatMessageRepository.class);
        var page = new PageImpl<>(List.of(new ChatMessage("s1","u","hi",null)), PageRequest.of(0,20), 1);
        Mockito.when(repo.findBySessionIdOrderByCreatedAtAsc(Mockito.anyString(), Mockito.any())).thenReturn(page);
        assertThat(repo.findBySessionIdOrderByCreatedAtAsc("s1", PageRequest.of(0,20)).getTotalElements()).isEqualTo(1);
    }
}
