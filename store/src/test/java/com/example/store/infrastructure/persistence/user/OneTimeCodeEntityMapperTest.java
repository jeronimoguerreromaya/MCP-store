package com.example.store.infrastructure.persistence.user;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.OneTimeCode;
import com.example.store.domain.model.OneTimeCodeType;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class OneTimeCodeEntityMapperTest {

    private final OneTimeCodeEntityMapper mapper = new OneTimeCodeEntityMapper();

    @Test
    void shouldMapOneTimeCode_whenRoundTrip() {
        OneTimeCode code = new OneTimeCode(7L, 5L, OneTimeCodeType.EMAIL_CONFIRMATION, "code-hash", 0,
                LocalDateTime.of(2026, 12, 4, 9, 0, 0), null);

        OneTimeCode result = mapper.toDomain(mapper.toEntity(code));

        assertEquals(code, result);
    }
}
