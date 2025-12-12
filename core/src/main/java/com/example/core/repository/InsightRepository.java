package com.example.core.repository;

import com.example.auth.security.entity.UserEntity;
import com.example.core.entity.InsightEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InsightRepository extends JpaRepository<InsightEntity, UUID> {
    List<InsightEntity> findByUser(UserEntity user);
}