package com.example.core.dto;

import com.example.core.enums.PatternType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public record PatternDto(
        @Schema(description = "Уникальный идентификатор искажения")
        UUID id,

        @NotBlank
        @Schema(description = "Название паттерна")
        String title,

        @Schema(description = "Подробное описание")
        String description,

        @Schema(description = "Ключевые слова-маркеры для поиска в тексте")
        String keywords,

        @Schema(description = "Тип паттерна (например, COGNITIVE_DISTORTION)")
        PatternType type
) {}