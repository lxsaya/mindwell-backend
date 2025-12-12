package com.example.core.controller;

import com.example.core.dto.PatternDto;
import com.example.core.dto.request.PatternRequest;
import com.example.core.service.PatternService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/patterns")
@RequiredArgsConstructor
@Tag(name = "Администрирование: паттерны", description = "API для управления справочником паттернов")
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final PatternService patternService;

    @GetMapping
    @Operation(summary = "Получить список всех психоэмоциональных паттернов")
    public ResponseEntity<List<PatternDto>> getAllPatterns() {
        List<PatternDto> distortions = patternService.findAll();
        return ResponseEntity.ok(distortions);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить паттерн по ID")
    public ResponseEntity<PatternDto> getPatternById(@PathVariable("id") UUID id) {
        PatternDto distortion = patternService.findById(id);
        return ResponseEntity.ok(distortion);
    }

    @PostMapping
    @Operation(summary = "Создать новый паттерн")
    public ResponseEntity<PatternDto> createPattern(@RequestBody @Valid PatternRequest request) {
        PatternDto createdPattern = patternService.create(request);
        return new ResponseEntity<>(createdPattern, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить существующее паттерн")
    public ResponseEntity<PatternDto> updatePattern(
            @PathVariable("id") UUID id,
            @RequestBody @Valid PatternRequest request) {
        PatternDto updatedPattern = patternService.update(id, request);
        return ResponseEntity.ok(updatedPattern);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить паттерн по ID")
    public ResponseEntity<Void> deletePattern(@PathVariable("id") UUID id) {
        patternService.delete(id);
        return ResponseEntity.noContent().build();
    }
}