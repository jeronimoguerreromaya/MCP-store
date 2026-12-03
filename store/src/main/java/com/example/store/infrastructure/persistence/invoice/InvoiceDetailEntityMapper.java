package com.example.store.infrastructure.persistence.invoice;
import com.example.store.infrastructure.persistence.product.ProductEntity;

import com.example.store.domain.model.InvoiceDetail;
import org.springframework.stereotype.Component;

@Component
public class InvoiceDetailEntityMapper {

    public InvoiceDetail toDomain(InvoiceDetailEntity entity) {
        return new InvoiceDetail(entity.getId(), entity.getInvoice().getId(),
                entity.getProduct().getId(), entity.getQuantity(), entity.getUnitPrice());
    }

    public InvoiceDetailEntity toEntity(InvoiceDetail detail) {
        return new InvoiceDetailEntity(detail.getId(), new InvoiceEntity(detail.getInvoiceId()),
                new ProductEntity(detail.getProductId()), detail.getQuantity(), detail.getUnitPrice());
    }
}
