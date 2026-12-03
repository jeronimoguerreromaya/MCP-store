package com.example.store.infrastructure.persistence.product;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.store.domain.model.Product;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ProductEntityMapperTest {

    private final ProductEntityMapper mapper = new ProductEntityMapper();

    @Test
    void shouldMapProduct_whenRoundTrip() {
        Product product = new Product(10L, "Milk", new BigDecimal("2500.00"));

        Product result = mapper.toDomain(mapper.toEntity(product));

        assertEquals(product, result);
    }
}
