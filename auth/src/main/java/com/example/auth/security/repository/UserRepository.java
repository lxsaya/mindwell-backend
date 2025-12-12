package com.example.auth.security.repository;

import com.example.auth.security.entity.UserEntity;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(@NotBlank String username);

    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(@NotBlank String email);
}
