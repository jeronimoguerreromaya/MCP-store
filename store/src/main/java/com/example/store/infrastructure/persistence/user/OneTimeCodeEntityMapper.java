package com.example.store.infrastructure.persistence.user;

import com.example.store.domain.model.OneTimeCode;
import org.springframework.stereotype.Component;

@Component
public class OneTimeCodeEntityMapper {

    public OneTimeCode toDomain(OneTimeCodeEntity entity) {
        return new OneTimeCode(entity.getId(), entity.getUser().getId(), entity.getType(),
                entity.getCodeHash(), entity.getAttempts(), entity.getExpiresAt(), entity.getUsedAt());
    }

    public OneTimeCodeEntity toEntity(OneTimeCode code) {
        return new OneTimeCodeEntity(code.getId(), new AppUserEntity(code.getUserId()), code.getType(),
                code.getCodeHash(), code.getAttempts(), code.getExpiresAt(), code.getUsedAt());
    }
}
