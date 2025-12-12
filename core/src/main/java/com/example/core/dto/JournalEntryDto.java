package com.example.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public record JournalEntryDto(
        @Schema(description = "Уникальный идентификатор записи")
        UUID id,

        @Schema(description = "Оценка настроения")
        int moodScore,

        @Schema(description = "Описание ситуации")
        String situationText,

        @Schema(description = "Автоматические мысли")
        String thoughtsText,

        @Schema(description = "Дата и время создания записи")
        LocalDateTime createdAt,

        @Schema(description = "Список тегов, привязанных к записи")
        Set<TagDto> tags
) {}