package com.example.store.infrastructure.persistence.invoice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.InvoiceDetail;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class InvoiceDetailEntityMapperTest {

    private final InvoiceDetailEntityMapper mapper = new InvoiceDetailEntityMapper();

    @Test
    void shouldMapInvoiceDetail_whenRoundTrip() {
        InvoiceDetail detail = new InvoiceDetail(1L, 87L, 10L, 2, new BigDecimal("2500.00"));

        InvoiceDetail result = mapper.toDomain(mapper.toEntity(detail));

        assertEquals(detail, result);
    }
}
