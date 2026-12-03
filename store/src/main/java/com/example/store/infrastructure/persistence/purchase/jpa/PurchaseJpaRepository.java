package com.example.store.infrastructure.persistence.purchase.jpa;
import com.example.store.infrastructure.persistence.purchase.PurchaseEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseJpaRepository extends JpaRepository<PurchaseEntity, Long> {
}
