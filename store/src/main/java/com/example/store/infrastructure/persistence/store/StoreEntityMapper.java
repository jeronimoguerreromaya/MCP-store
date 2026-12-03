package com.example.store.infrastructure.persistence.store;

import com.example.store.domain.model.Store;
import org.springframework.stereotype.Component;

@Component
public class StoreEntityMapper {

    public Store toDomain(StoreEntity entity) {
        return new Store(entity.getId(), entity.getName(), entity.getCity(), entity.getAddress(),
                entity.getPhone(), entity.getEmail());
    }

    public StoreEntity toEntity(Store store) {
        return new StoreEntity(store.getId(), store.getName(), store.getCity(), store.getAddress(),
                store.getPhone(), store.getEmail());
    }
}
