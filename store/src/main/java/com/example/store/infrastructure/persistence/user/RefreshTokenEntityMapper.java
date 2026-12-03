package com.example.store.infrastructure.persistence.user;

import com.example.store.domain.model.RefreshToken;
import org.springframework.stereotype.Component;

@Component
public class RefreshTokenEntityMapper {

    public RefreshToken toDomain(RefreshTokenEntity entity) {
        return new RefreshToken(entity.getId(), entity.getUser().getId(), entity.getTokenHash(),
                entity.getExpiresAt(), entity.isRevoked(), entity.getCreatedAt());
    }

    public RefreshTokenEntity toEntity(RefreshToken token) {
        return new RefreshTokenEntity(token.getId(), new AppUserEntity(token.getUserId()),
                token.getTokenHash(), token.getExpiresAt(), token.isRevoked(), token.getCreatedAt());
    }
}
