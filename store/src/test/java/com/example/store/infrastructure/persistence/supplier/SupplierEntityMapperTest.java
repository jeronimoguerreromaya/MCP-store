package com.example.store.infrastructure.persistence.supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Supplier;
import org.junit.jupiter.api.Test;

class SupplierEntityMapperTest {

    private final SupplierEntityMapper mapper = new SupplierEntityMapper();

    @Test
    void shouldMapSupplier_whenRoundTrip() {
        Supplier supplier = new Supplier(5L, "900123456", "Distribuidora Andina", "3001234567");

        Supplier result = mapper.toDomain(mapper.toEntity(supplier));

        assertEquals(supplier, result);
    }
}
