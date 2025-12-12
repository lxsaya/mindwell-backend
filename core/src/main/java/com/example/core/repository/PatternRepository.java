package com.example.core.repository;

import com.example.core.entity.PatternEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatternRepository extends JpaRepository<PatternEntity, UUID> {
}