package com.example.store.infrastructure.persistence.user;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.AppUser;
import com.example.store.domain.model.Role;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class AppUserEntityMapperTest {

    private final AppUserEntityMapper mapper = new AppUserEntityMapper();

    @Test
    void shouldMapAppUser_whenRoundTrip() {
        AppUser user = new AppUser(5L, "cashier@store.com", "hashed-password", Role.USER,
                true, true, LocalDateTime.of(2026, 12, 3, 9, 0, 0));

        AppUser result = mapper.toDomain(mapper.toEntity(user));

        assertEquals(user, result);
    }
}
