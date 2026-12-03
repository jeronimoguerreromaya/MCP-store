package com.example.store.infrastructure.persistence.inventory.jpa;
import com.example.store.infrastructure.persistence.inventory.InventoryEntity;
import com.example.store.infrastructure.persistence.inventory.InventoryId;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryJpaRepository extends JpaRepository<InventoryEntity, InventoryId> {
}
