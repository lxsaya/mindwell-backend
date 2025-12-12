package com.example.core.repository;

import com.example.auth.security.entity.UserEntity;
import com.example.core.entity.JournalEntryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JournalEntryRepository extends JpaRepository<JournalEntryEntity, UUID> {
    Page<JournalEntryEntity> findByUserOrderByCreatedAtDesc(UserEntity user, Pageable pageable);

    List<JournalEntryEntity> findByUser(UserEntity user);

}