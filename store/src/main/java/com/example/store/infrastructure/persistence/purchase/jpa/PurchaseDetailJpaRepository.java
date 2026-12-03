package com.example.store.infrastructure.persistence.purchase.jpa;
import com.example.store.infrastructure.persistence.purchase.PurchaseDetailEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseDetailJpaRepository extends JpaRepository<PurchaseDetailEntity, Long> {
}
