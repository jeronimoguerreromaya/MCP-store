package com.example.store.infrastructure.persistence.invoice.jpa;
import com.example.store.infrastructure.persistence.invoice.InvoiceDetailEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceDetailJpaRepository extends JpaRepository<InvoiceDetailEntity, Long> {
}
