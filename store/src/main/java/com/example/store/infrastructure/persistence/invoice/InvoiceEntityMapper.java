package com.example.store.infrastructure.persistence.invoice;
import com.example.store.infrastructure.persistence.client.ClientEntity;
import com.example.store.infrastructure.persistence.store.StoreEntity;
import com.example.store.infrastructure.persistence.user.AppUserEntity;

import com.example.store.domain.model.Invoice;
import org.springframework.stereotype.Component;

@Component
public class InvoiceEntityMapper {

    public Invoice toDomain(InvoiceEntity entity) {
        return new Invoice(entity.getId(), entity.getDate(), entity.getTotal(),
                entity.getClient().getId(), entity.getStore().getId(), entity.getUser().getId());
    }

    public InvoiceEntity toEntity(Invoice invoice) {
        return new InvoiceEntity(invoice.getId(), invoice.getDate(), invoice.getTotal(),
                new ClientEntity(invoice.getClientId()), new StoreEntity(invoice.getStoreId()),
                new AppUserEntity(invoice.getUserId()));
    }
}
