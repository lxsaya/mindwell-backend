package com.example.core.dto;

import com.example.core.enums.PatternType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.UUID;

public record InsightDto(
        @Schema(description = "Уникальный идентификатор инсайта")
        UUID id,

        @Schema(description = "Название обнаруженного паттерна")
        String title,

        @Schema(description = "Подробное описание паттерна")
        String description,

        @Schema(description = "Тип паттерна (POSITIVE_PATTERN / COGNITIVE_DISTORTION)")
        PatternType type,

        @Schema(description = "Рекомендация по работе с этим паттерном")
        String recommendation,

        @Schema(description = "Список записей-примеров, подтверждающих этот паттерн")
        List<JournalEntryDto> exampleEntries
) {}