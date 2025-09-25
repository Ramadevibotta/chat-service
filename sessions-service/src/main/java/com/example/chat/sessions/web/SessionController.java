package com.example.chat.sessions.web;

import com.example.chat.sessions.domain.ChatSession;
import com.example.chat.sessions.repo.ChatSessionRepository;
import com.example.chat.sessions.service.MessagesClient;
import com.example.chat.sessions.web.dto.SessionDtos.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Optional;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final ChatSessionRepository repo;
    private final MessagesClient messagesClient;

    public SessionController(ChatSessionRepository repo, MessagesClient messagesClient) {
        this.repo = repo;
        this.messagesClient = messagesClient;
    }

    @PostMapping
    public ResponseEntity<ChatSession> create(@Valid @RequestBody CreateSessionReq req) {
        ChatSession s = new ChatSession(req.userId(), req.title() == null ? "New chat" : req.title());
        s.setCreatedAt(Instant.now());
        s.setUpdatedAt(Instant.now());
        ChatSession saved = repo.save(s);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChatSession> get(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public Page<ChatSession> list(@RequestParam String userId,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "20") int size) {
        return repo.findByUserIdOrderByUpdatedAtDesc(userId, PageRequest.of(page, size));
    }

    @PatchMapping("/{id}/rename")
    public ResponseEntity<ChatSession> rename(@PathVariable String id, @Valid @RequestBody RenameReq req) {
        Optional<ChatSession> s = repo.findById(id);
        if (s.isEmpty()) return ResponseEntity.notFound().build();
        ChatSession cs = s.get();
        cs.setTitle(req.title());
        cs.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(repo.save(cs));
    }

    @PatchMapping("/{id}/favorite")
    public ResponseEntity<ChatSession> favorite(@PathVariable String id, @RequestBody FavoriteReq req) {
        Optional<ChatSession> s = repo.findById(id);
        if (s.isEmpty()) return ResponseEntity.notFound().build();
        ChatSession cs = s.get();
        cs.setFavorite(req.favorite());
        cs.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(repo.save(cs));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        // cascade delete messages (best-effort)
        messagesClient.deleteBySession(id);
        return ResponseEntity.noContent().build();
    }
}
