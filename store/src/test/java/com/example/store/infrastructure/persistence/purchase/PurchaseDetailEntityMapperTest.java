package com.example.store.infrastructure.persistence.purchase;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.PurchaseDetail;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PurchaseDetailEntityMapperTest {

    private final PurchaseDetailEntityMapper mapper = new PurchaseDetailEntityMapper();

    @Test
    void shouldMapPurchaseDetail_whenRoundTrip() {
        PurchaseDetail detail = new PurchaseDetail(1L, 15L, 10L, 50, new BigDecimal("1800.00"));

        PurchaseDetail result = mapper.toDomain(mapper.toEntity(detail));

        assertEquals(detail, result);
    }
}
