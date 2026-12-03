package com.example.store.infrastructure.persistence.store;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Store;
import org.junit.jupiter.api.Test;

class StoreEntityMapperTest {

    private final StoreEntityMapper mapper = new StoreEntityMapper();

    @Test
    void shouldMapStore_whenRoundTrip() {
        Store store = new Store(1L, "Central", "Bogota", "Calle 1", "3001234567", "central@store.com");

        Store result = mapper.toDomain(mapper.toEntity(store));

        assertEquals(store, result);
    }
}
