package com.example.core.dto.request;

import com.example.core.enums.PatternType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PatternRequest(
        @NotBlank
        @Schema(description = "Название паттерна")
        String title,

        @NotBlank
        @Schema(description = "Подробное описание")
        String description,

        @NotBlank
        @Schema(description = "Ключевые слова-маркеры через запятую")
        String keywords,

        @NotNull
        @Schema(description = "Тип паттерна: POSITIVE_PATTERN или COGNITIVE_DISTORTION")
        PatternType type,

        @Schema(description = "Рекомендация")
        String defaultRecommendation
) {}