package com.example.store.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {

    private final Long id;
    private final String name;
    private final BigDecimal salePrice;

    public Product(Long id, String name, BigDecimal salePrice) {
        this.id = id;
        this.name = name;
        this.salePrice = salePrice;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Product product)) {
            return false;
        }
        return Objects.equals(id, product.id)
                && Objects.equals(name, product.name)
                && Objects.equals(salePrice, product.salePrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, salePrice);
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', salePrice=" + salePrice + "}";
    }
}
