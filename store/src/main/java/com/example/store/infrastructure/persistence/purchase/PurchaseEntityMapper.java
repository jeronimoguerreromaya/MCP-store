package com.example.store.infrastructure.persistence.purchase;
import com.example.store.infrastructure.persistence.supplier.SupplierEntity;
import com.example.store.infrastructure.persistence.store.StoreEntity;
import com.example.store.infrastructure.persistence.user.AppUserEntity;

import com.example.store.domain.model.Purchase;
import org.springframework.stereotype.Component;

@Component
public class PurchaseEntityMapper {

    public Purchase toDomain(PurchaseEntity entity) {
        return new Purchase(entity.getId(), entity.getDate(),
                entity.getSupplier().getId(), entity.getStore().getId(), entity.getUser().getId());
    }

    public PurchaseEntity toEntity(Purchase purchase) {
        return new PurchaseEntity(purchase.getId(), purchase.getDate(),
                new SupplierEntity(purchase.getSupplierId()), new StoreEntity(purchase.getStoreId()),
                new AppUserEntity(purchase.getUserId()));
    }
}
