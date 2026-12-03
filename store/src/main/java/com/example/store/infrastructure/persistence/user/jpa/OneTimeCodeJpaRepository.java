package com.example.store.infrastructure.persistence.user.jpa;
import com.example.store.infrastructure.persistence.user.OneTimeCodeEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OneTimeCodeJpaRepository extends JpaRepository<OneTimeCodeEntity, Long> {
}
