package com.example.store.infrastructure.persistence.product.jpa;
import com.example.store.infrastructure.persistence.product.ProductEntity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

    Optional<ProductEntity> findByName(String name);

    boolean existsByName(String name);
}
