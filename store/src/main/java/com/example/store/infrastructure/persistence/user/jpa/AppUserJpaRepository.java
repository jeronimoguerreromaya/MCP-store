package com.example.store.infrastructure.persistence.user.jpa;
import com.example.store.infrastructure.persistence.user.AppUserEntity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserJpaRepository extends JpaRepository<AppUserEntity, Long> {

    Optional<AppUserEntity> findByEmail(String email);

    boolean existsByEmail(String email);
}
