package com.example.store.infrastructure.persistence.purchase;
import com.example.store.infrastructure.persistence.product.ProductEntity;

import com.example.store.domain.model.PurchaseDetail;
import org.springframework.stereotype.Component;

@Component
public class PurchaseDetailEntityMapper {

    public PurchaseDetail toDomain(PurchaseDetailEntity entity) {
        return new PurchaseDetail(entity.getId(), entity.getPurchase().getId(),
                entity.getProduct().getId(), entity.getQuantity(), entity.getUnitCost());
    }

    public PurchaseDetailEntity toEntity(PurchaseDetail detail) {
        return new PurchaseDetailEntity(detail.getId(), new PurchaseEntity(detail.getPurchaseId()),
                new ProductEntity(detail.getProductId()), detail.getQuantity(), detail.getUnitCost());
    }
}
