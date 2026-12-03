package com.example.store.infrastructure.persistence.user;

import com.example.store.domain.model.AppUser;
import org.springframework.stereotype.Component;

@Component
public class AppUserEntityMapper {

    public AppUser toDomain(AppUserEntity entity) {
        return new AppUser(entity.getId(), entity.getEmail(), entity.getPasswordHash(), entity.getRole(),
                entity.isEmailVerified(), entity.isEnabled(), entity.getCreatedAt());
    }

    public AppUserEntity toEntity(AppUser user) {
        return new AppUserEntity(user.getId(), user.getEmail(), user.getPasswordHash(), user.getRole(),
                user.isEmailVerified(), user.isEnabled(), user.getCreatedAt());
    }
}
