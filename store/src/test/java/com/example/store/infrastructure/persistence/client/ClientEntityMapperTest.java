package com.example.store.infrastructure.persistence.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Client;
import org.junit.jupiter.api.Test;

class ClientEntityMapperTest {

    private final ClientEntityMapper mapper = new ClientEntityMapper();

    @Test
    void shouldMapClient_whenRoundTrip() {
        Client client = new Client(1L, "1094123456");

        Client result = mapper.toDomain(mapper.toEntity(client));

        assertEquals(client, result);
    }
}
