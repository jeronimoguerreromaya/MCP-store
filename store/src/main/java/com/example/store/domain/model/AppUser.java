package com.example.store.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class AppUser {

    private final Long id;
    private final String email;
    private final String passwordHash;
    private final Role role;
    private final boolean emailVerified;
    private final boolean enabled;
    private final LocalDateTime createdAt;

    public AppUser(Long id, String email, String passwordHash, Role role,
                   boolean emailVerified, boolean enabled, LocalDateTime createdAt) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.emailVerified = emailVerified;
        this.enabled = enabled;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppUser user)) {
            return false;
        }
        return emailVerified == user.emailVerified
                && enabled == user.enabled
                && Objects.equals(id, user.id)
                && Objects.equals(email, user.email)
                && Objects.equals(passwordHash, user.passwordHash)
                && role == user.role
                && Objects.equals(createdAt, user.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, passwordHash, role, emailVerified, enabled, createdAt);
    }

    @Override
    public String toString() {
        return "AppUser{id=" + id + ", email='" + email + "', role=" + role
                + ", emailVerified=" + emailVerified + ", enabled=" + enabled + "}";
    }
}
