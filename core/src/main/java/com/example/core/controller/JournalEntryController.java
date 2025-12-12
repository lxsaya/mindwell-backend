package com.example.core.controller;

import com.example.auth.security.entity.UserEntity;
import com.example.core.dto.request.JournalEntryRequest;
import com.example.core.dto.JournalEntryDto;
import com.example.core.service.JournalEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/entries")
@RequiredArgsConstructor
@Tag(name = "Дневник", description = "API для управления записями в дневнике")
@SecurityRequirement(name = "bearerAuth")
public class JournalEntryController {

    private final JournalEntryService journalEntryService;

    @PostMapping
    @Operation(summary = "Создать новую запись в дневнике",
            description = "Сохраняет новую запись для аутентифицированного пользователя.")
    public ResponseEntity<JournalEntryDto> createEntry(
            @RequestBody @Valid JournalEntryRequest request,
            @AuthenticationPrincipal UserEntity currentUser) {
        JournalEntryDto createdEntry = journalEntryService.createEntry(request, currentUser);
        return new ResponseEntity<>(createdEntry, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Получить список записей пользователя",
            description = "Возвращает постраничный список записей текущего пользователя, отсортированный по дате создания.")
    public ResponseEntity<Page<JournalEntryDto>> getEntries(
            @AuthenticationPrincipal UserEntity currentUser,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        Page<JournalEntryDto> entries = journalEntryService.getEntriesForUser(currentUser, pageable);
        return ResponseEntity.ok(entries);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить запись по ID",
            description = "Удаляет запись дневника, принадлежащую текущему пользователю.")
    public ResponseEntity<Void> deleteEntry(
            @PathVariable UUID id,
            @AuthenticationPrincipal UserEntity currentUser) {
        journalEntryService.deleteEntry(id, currentUser);
        return ResponseEntity.noContent().build();
    }
}