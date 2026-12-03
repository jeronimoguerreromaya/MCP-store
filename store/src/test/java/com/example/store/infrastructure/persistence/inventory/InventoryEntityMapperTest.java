package com.example.store.infrastructure.persistence.inventory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Inventory;
import org.junit.jupiter.api.Test;

class InventoryEntityMapperTest {

    private final InventoryEntityMapper mapper = new InventoryEntityMapper();

    @Test
    void shouldMapInventory_whenRoundTrip() {
        Inventory inventory = new Inventory(1L, 10L, 50, 3L);

        Inventory result = mapper.toDomain(mapper.toEntity(inventory));

        assertEquals(inventory, result);
    }
}
