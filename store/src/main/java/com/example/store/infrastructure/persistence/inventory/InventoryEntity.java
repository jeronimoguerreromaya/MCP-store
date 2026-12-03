package com.example.store.infrastructure.persistence.inventory;
import com.example.store.infrastructure.persistence.store.StoreEntity;
import com.example.store.infrastructure.persistence.product.ProductEntity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.Check;

@Entity
@Table(name = "inventory")
@Check(constraints = "stock >= 0")
@SuppressWarnings("deprecation")
public class InventoryEntity {

    @EmbeddedId
    private InventoryId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("storeId")
    @JoinColumn(name = "store_id", nullable = false)
    private StoreEntity store;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("productId")
    @JoinColumn(name = "product_id", nullable = false)
    private ProductEntity product;

    @Column(name = "stock", nullable = false)
    private int stock;

    @Version
    @Column(name = "version", nullable = false)
    private long version;

    protected InventoryEntity() {
    }

    public InventoryEntity(InventoryId id, StoreEntity store, ProductEntity product, int stock, long version) {
        this.id = id;
        this.store = store;
        this.product = product;
        this.stock = stock;
        this.version = version;
    }

    public InventoryId getId() {
        return id;
    }

    public StoreEntity getStore() {
        return store;
    }

    public ProductEntity getProduct() {
        return product;
    }

    public int getStock() {
        return stock;
    }

    public long getVersion() {
        return version;
    }
}
