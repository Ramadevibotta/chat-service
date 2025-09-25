package com.example.chat.sessions.web.dto;

import jakarta.validation.constraints.NotBlank;

public class SessionDtos {
    public record CreateSessionReq(@NotBlank String userId, String title) {}
    public record RenameReq(@NotBlank String title) {}
    public record FavoriteReq(boolean favorite) {}
}
