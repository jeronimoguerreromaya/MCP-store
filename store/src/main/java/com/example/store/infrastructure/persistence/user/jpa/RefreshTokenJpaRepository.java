package com.example.store.infrastructure.persistence.user.jpa;
import com.example.store.infrastructure.persistence.user.RefreshTokenEntity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, Long> {

    Optional<RefreshTokenEntity> findByTokenHash(String tokenHash);
}
