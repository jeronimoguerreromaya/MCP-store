package com.example.store.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class InvoiceDetail {

    private final Long id;
    private final Long invoiceId;
    private final Long productId;
    private final int quantity;
    private final BigDecimal unitPrice;

    public InvoiceDetail(Long id, Long invoiceId, Long productId, int quantity, BigDecimal unitPrice) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Long getId() {
        return id;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceDetail detail)) {
            return false;
        }
        return quantity == detail.quantity
                && Objects.equals(id, detail.id)
                && Objects.equals(invoiceId, detail.invoiceId)
                && Objects.equals(productId, detail.productId)
                && Objects.equals(unitPrice, detail.unitPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, invoiceId, productId, quantity, unitPrice);
    }

    @Override
    public String toString() {
        return "InvoiceDetail{id=" + id + ", invoiceId=" + invoiceId + ", productId=" + productId
                + ", quantity=" + quantity + ", unitPrice=" + unitPrice + "}";
    }
}
