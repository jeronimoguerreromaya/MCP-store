package com.example.store.infrastructure.persistence.supplier.jpa;
import com.example.store.infrastructure.persistence.supplier.SupplierEntity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierJpaRepository extends JpaRepository<SupplierEntity, Long> {

    Optional<SupplierEntity> findByTaxId(String taxId);
}
