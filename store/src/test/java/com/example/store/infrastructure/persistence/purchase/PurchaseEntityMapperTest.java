package com.example.store.infrastructure.persistence.purchase;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Purchase;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class PurchaseEntityMapperTest {

    private final PurchaseEntityMapper mapper = new PurchaseEntityMapper();

    @Test
    void shouldMapPurchase_whenRoundTrip() {
        Purchase purchase = new Purchase(15L, LocalDateTime.of(2026, 12, 3, 11, 0, 0),
                5L, 2L, 5L);

        Purchase result = mapper.toDomain(mapper.toEntity(purchase));

        assertEquals(purchase, result);
    }
}
