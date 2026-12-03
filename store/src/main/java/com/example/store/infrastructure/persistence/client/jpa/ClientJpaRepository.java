package com.example.store.infrastructure.persistence.client.jpa;
import com.example.store.infrastructure.persistence.client.ClientEntity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientJpaRepository extends JpaRepository<ClientEntity, Long> {

    Optional<ClientEntity> findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);
}
