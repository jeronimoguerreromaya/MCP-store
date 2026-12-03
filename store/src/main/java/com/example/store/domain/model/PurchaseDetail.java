package com.example.store.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class PurchaseDetail {

    private final Long id;
    private final Long purchaseId;
    private final Long productId;
    private final int quantity;
    private final BigDecimal unitCost;

    public PurchaseDetail(Long id, Long purchaseId, Long productId, int quantity, BigDecimal unitCost) {
        this.id = id;
        this.purchaseId = purchaseId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitCost = unitCost;
    }

    public Long getId() {
        return id;
    }

    public Long getPurchaseId() {
        return purchaseId;
    }

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseDetail detail)) {
            return false;
        }
        return quantity == detail.quantity
                && Objects.equals(id, detail.id)
                && Objects.equals(purchaseId, detail.purchaseId)
                && Objects.equals(productId, detail.productId)
                && Objects.equals(unitCost, detail.unitCost);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, purchaseId, productId, quantity, unitCost);
    }

    @Override
    public String toString() {
        return "PurchaseDetail{id=" + id + ", purchaseId=" + purchaseId + ", productId=" + productId
                + ", quantity=" + quantity + ", unitCost=" + unitCost + "}";
    }
}
