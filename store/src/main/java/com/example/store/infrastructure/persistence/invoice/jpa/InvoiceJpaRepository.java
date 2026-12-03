package com.example.store.infrastructure.persistence.invoice.jpa;
import com.example.store.infrastructure.persistence.invoice.InvoiceEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceJpaRepository extends JpaRepository<InvoiceEntity, Long> {
}
