package com.example.store.infrastructure.persistence.supplier;

import com.example.store.domain.model.Supplier;
import org.springframework.stereotype.Component;

@Component
public class SupplierEntityMapper {

    public Supplier toDomain(SupplierEntity entity) {
        return new Supplier(entity.getId(), entity.getTaxId(), entity.getName(), entity.getContact());
    }

    public SupplierEntity toEntity(Supplier supplier) {
        return new SupplierEntity(supplier.getId(), supplier.getTaxId(), supplier.getName(),
                supplier.getContact());
    }
}
