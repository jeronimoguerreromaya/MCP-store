package com.example.store.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Purchase {

    private final Long id;
    private final LocalDateTime date;
    private final Long supplierId;
    private final Long storeId;
    private final Long userId;

    public Purchase(Long id, LocalDateTime date, Long supplierId, Long storeId, Long userId) {
        this.id = id;
        this.date = date;
        this.supplierId = supplierId;
        this.storeId = storeId;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Long getSupplierId() {
        return supplierId;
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
        if (!(other instanceof Purchase purchase)) {
            return false;
        }
        return Objects.equals(id, purchase.id)
                && Objects.equals(date, purchase.date)
                && Objects.equals(supplierId, purchase.supplierId)
                && Objects.equals(storeId, purchase.storeId)
                && Objects.equals(userId, purchase.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, supplierId, storeId, userId);
    }

    @Override
    public String toString() {
        return "Purchase{id=" + id + ", date=" + date + ", supplierId=" + supplierId
                + ", storeId=" + storeId + ", userId=" + userId + "}";
    }
}
