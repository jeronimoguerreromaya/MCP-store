package com.example.store.domain.model;

import java.util.Objects;

public class Inventory {

    private final Long storeId;
    private final Long productId;
    private final int stock;
    private final long version;

    public Inventory(Long storeId, Long productId, int stock, long version) {
        this.storeId = storeId;
        this.productId = productId;
        this.stock = stock;
        this.version = version;
    }

    public Long getStoreId() {
        return storeId;
    }

    public Long getProductId() {
        return productId;
    }

    public int getStock() {
        return stock;
    }

    public long getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Inventory inventory)) {
            return false;
        }
        return stock == inventory.stock
                && version == inventory.version
                && Objects.equals(storeId, inventory.storeId)
                && Objects.equals(productId, inventory.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(storeId, productId, stock, version);
    }

    @Override
    public String toString() {
        return "Inventory{storeId=" + storeId + ", productId=" + productId
                + ", stock=" + stock + ", version=" + version + "}";
    }
}
