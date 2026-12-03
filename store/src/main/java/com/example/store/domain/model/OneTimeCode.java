package com.example.store.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class OneTimeCode {

    private final Long id;
    private final Long userId;
    private final OneTimeCodeType type;
    private final String codeHash;
    private final int attempts;
    private final LocalDateTime expiresAt;
    private final LocalDateTime usedAt;

    public OneTimeCode(Long id, Long userId, OneTimeCodeType type, String codeHash,
                       int attempts, LocalDateTime expiresAt, LocalDateTime usedAt) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.codeHash = codeHash;
        this.attempts = attempts;
        this.expiresAt = expiresAt;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public OneTimeCodeType getType() {
        return type;
    }

    public String getCodeHash() {
        return codeHash;
    }

    public int getAttempts() {
        return attempts;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneTimeCode code)) {
            return false;
        }
        return attempts == code.attempts
                && Objects.equals(id, code.id)
                && Objects.equals(userId, code.userId)
                && type == code.type
                && Objects.equals(codeHash, code.codeHash)
                && Objects.equals(expiresAt, code.expiresAt)
                && Objects.equals(usedAt, code.usedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, type, codeHash, attempts, expiresAt, usedAt);
    }

    @Override
    public String toString() {
        return "OneTimeCode{id=" + id + ", userId=" + userId + ", type=" + type
                + ", attempts=" + attempts + ", expiresAt=" + expiresAt + "}";
    }
}
