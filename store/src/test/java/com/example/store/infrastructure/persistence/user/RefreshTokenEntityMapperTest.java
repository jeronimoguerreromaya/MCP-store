package com.example.store.infrastructure.persistence.user;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.RefreshToken;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class RefreshTokenEntityMapperTest {

    private final RefreshTokenEntityMapper mapper = new RefreshTokenEntityMapper();

    @Test
    void shouldMapRefreshToken_whenRoundTrip() {
        RefreshToken token = new RefreshToken(3L, 5L, "token-hash",
                LocalDateTime.of(2026, 12, 10, 9, 0, 0), false,
                LocalDateTime.of(2026, 12, 3, 9, 0, 0));

        RefreshToken result = mapper.toDomain(mapper.toEntity(token));

        assertEquals(token, result);
    }
}
