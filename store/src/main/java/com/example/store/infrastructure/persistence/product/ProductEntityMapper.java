package com.example.store.infrastructure.persistence.product;

import com.example.store.domain.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductEntityMapper {

    public Product toDomain(ProductEntity entity) {
        return new Product(entity.getId(), entity.getName(), entity.getSalePrice());
    }

    public ProductEntity toEntity(Product product) {
        return new ProductEntity(product.getId(), product.getName(), product.getSalePrice());
    }
}
