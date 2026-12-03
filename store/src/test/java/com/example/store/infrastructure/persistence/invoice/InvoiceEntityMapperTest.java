package com.example.store.infrastructure.persistence.invoice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Invoice;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class InvoiceEntityMapperTest {

    private final InvoiceEntityMapper mapper = new InvoiceEntityMapper();

    @Test
    void shouldMapInvoice_whenRoundTrip() {
        Invoice invoice = new Invoice(87L, LocalDateTime.of(2026, 12, 3, 10, 15, 30),
                new BigDecimal("12500.00"), 1L, 2L, 5L);

        Invoice result = mapper.toDomain(mapper.toEntity(invoice));

        assertEquals(invoice, result);
    }
}
