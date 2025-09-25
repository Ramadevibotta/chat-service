package com.example.chat.messages.web;

import com.example.chat.messages.domain.ChatMessage;
import com.example.chat.messages.repo.ChatMessageRepository;
import com.example.chat.messages.web.dto.MessageDtos.AddMessageReq;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final ChatMessageRepository repo;

    public MessageController(ChatMessageRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<ChatMessage> add(@Valid @RequestBody AddMessageReq req) {
        ChatMessage m = new ChatMessage(req.sessionId(), req.sender(), req.content(), req.context());
        return ResponseEntity.ok(repo.save(m));
    }

    @GetMapping
    public Page<ChatMessage> list(@RequestParam String sessionId,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "20") int size) {
        return repo.findBySessionIdOrderByCreatedAtAsc(sessionId, PageRequest.of(page, size));
    }

    @DeleteMapping("/by-session/{sessionId}")
    public ResponseEntity<Void> deleteBySession(@PathVariable String sessionId) {
        repo.deleteBySessionId(sessionId);
        return ResponseEntity.noContent().build();
    }
}
