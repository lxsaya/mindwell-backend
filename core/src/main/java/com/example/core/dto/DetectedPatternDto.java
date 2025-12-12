package com.example.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

public record DetectedPatternDto(
        @Schema(description = "Уникальный идентификатор инсайта")
        UUID insightId,

        @Schema(description = "Название паттерна")
        String title,

        @Schema(description = "Количество случаев (записей), подтверждающих паттерн")
        int caseCount
) {}