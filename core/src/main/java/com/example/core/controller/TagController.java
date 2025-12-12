package com.example.core.controller;

import com.example.core.dto.TagDto;
import com.example.core.service.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
@Tag(name = "Теги", description = "API для получения системных тегов")
@SecurityRequirement(name = "bearerAuth")
public class TagController {

    private final TagService tagService;

    @GetMapping
    @Operation(summary = "Получить список всех тегов",
            description = "Возвращает полный список всех доступных тегов (эмоций и активностей) для использования в приложении.")
    public ResponseEntity<List<TagDto>> getAllTags() {
        List<TagDto> tags = tagService.getAllTags();
        return ResponseEntity.ok(tags);
    }
}