package com.example.store.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class RefreshToken {

    private final Long id;
    private final Long userId;
    private final String tokenHash;
    private final LocalDateTime expiresAt;
    private final boolean revoked;
    private final LocalDateTime createdAt;

    public RefreshToken(Long id, Long userId, String tokenHash, LocalDateTime expiresAt,
                        boolean revoked, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
        this.revoked = revoked;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public boolean isRevoked() {
        return revoked;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshToken token)) {
            return false;
        }
        return revoked == token.revoked
                && Objects.equals(id, token.id)
                && Objects.equals(userId, token.userId)
                && Objects.equals(tokenHash, token.tokenHash)
                && Objects.equals(expiresAt, token.expiresAt)
                && Objects.equals(createdAt, token.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, tokenHash, expiresAt, revoked, createdAt);
    }

    @Override
    public String toString() {
        return "RefreshToken{id=" + id + ", userId=" + userId
                + ", expiresAt=" + expiresAt + ", revoked=" + revoked + "}";
    }
}
