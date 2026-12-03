package com.example.store.infrastructure.persistence.purchase;
import com.example.store.infrastructure.persistence.supplier.SupplierEntity;
import com.example.store.infrastructure.persistence.store.StoreEntity;
import com.example.store.infrastructure.persistence.user.AppUserEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "purchase")
public class PurchaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "supplier_id", nullable = false)
    private SupplierEntity supplier;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private StoreEntity store;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUserEntity user;

    protected PurchaseEntity() {
    }

    public PurchaseEntity(Long id) {
        this.id = id;
    }

    public PurchaseEntity(Long id, LocalDateTime date, SupplierEntity supplier,
                          StoreEntity store, AppUserEntity user) {
        this.id = id;
        this.date = date;
        this.supplier = supplier;
        this.store = store;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public SupplierEntity getSupplier() {
        return supplier;
    }

    public StoreEntity getStore() {
        return store;
    }

    public AppUserEntity getUser() {
        return user;
    }
}
