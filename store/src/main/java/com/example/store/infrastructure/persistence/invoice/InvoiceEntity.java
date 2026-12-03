package com.example.store.infrastructure.persistence.invoice;
import com.example.store.infrastructure.persistence.client.ClientEntity;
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
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
public class InvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "total", nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private ClientEntity client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private StoreEntity store;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUserEntity user;

    protected InvoiceEntity() {
    }

    public InvoiceEntity(Long id) {
        this.id = id;
    }

    public InvoiceEntity(Long id, LocalDateTime date, BigDecimal total,
                         ClientEntity client, StoreEntity store, AppUserEntity user) {
        this.id = id;
        this.date = date;
        this.total = total;
        this.client = client;
        this.store = store;
        this.user = user;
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

    public ClientEntity getClient() {
        return client;
    }

    public StoreEntity getStore() {
        return store;
    }

    public AppUserEntity getUser() {
        return user;
    }
}
