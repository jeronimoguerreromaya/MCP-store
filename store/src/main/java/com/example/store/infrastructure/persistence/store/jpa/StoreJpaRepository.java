package com.example.store.infrastructure.persistence.store.jpa;
import com.example.store.infrastructure.persistence.store.StoreEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreJpaRepository extends JpaRepository<StoreEntity, Long> {
}
