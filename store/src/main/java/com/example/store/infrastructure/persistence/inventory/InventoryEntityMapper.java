package com.example.store.infrastructure.persistence.inventory;
import com.example.store.infrastructure.persistence.store.StoreEntity;
import com.example.store.infrastructure.persistence.product.ProductEntity;

import com.example.store.domain.model.Inventory;
import org.springframework.stereotype.Component;

@Component
public class InventoryEntityMapper {

    public Inventory toDomain(InventoryEntity entity) {
        return new Inventory(entity.getId().getStoreId(), entity.getId().getProductId(),
                entity.getStock(), entity.getVersion());
    }

    public InventoryEntity toEntity(Inventory inventory) {
        InventoryId id = new InventoryId(inventory.getStoreId(), inventory.getProductId());
        return new InventoryEntity(id, new StoreEntity(inventory.getStoreId()),
                new ProductEntity(inventory.getProductId()), inventory.getStock(), inventory.getVersion());
    }
}
