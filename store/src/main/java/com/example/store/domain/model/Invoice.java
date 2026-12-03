package com.example.store.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Invoice {

    private final Long id;
    private final LocalDateTime date;
    private final BigDecimal total;
    private final Long clientId;
    private final Long storeId;
    private final Long userId;

    public Invoice(Long id, LocalDateTime date, BigDecimal total,
                   Long clientId, Long storeId, Long userId) {
        this.id = id;
        this.date = date;
        this.total = total;
        this.clientId = clientId;
        this.storeId = storeId;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public Long getClientId() {
        return clientId;
    }

    public Long getStoreId() {
        return storeId;
    }

    public Long getUserId() {
        return userId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Invoice invoice)) {
            return false;
        }
        return Objects.equals(id, invoice.id)
                && Objects.equals(date, invoice.date)
                && Objects.equals(total, invoice.total)
                && Objects.equals(clientId, invoice.clientId)
                && Objects.equals(storeId, invoice.storeId)
                && Objects.equals(userId, invoice.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, total, clientId, storeId, userId);
    }

    @Override
    public String toString() {
        return "Invoice{id=" + id + ", date=" + date + ", total=" + total
                + ", clientId=" + clientId + ", storeId=" + storeId + ", userId=" + userId + "}";
    }
}
