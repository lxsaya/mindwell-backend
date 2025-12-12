package com.example.core.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record JournalEntryRequest(

        @NotNull
        @Min(1)
        @Max(10)
        @Schema(description = "Оценка настроения по шкале от 1 до 10")
        Integer moodScore,

        @NotBlank
        @Size(max = 1000)
        @Schema(description = "Краткое описание ситуации")
        String situationText,

        @NotBlank
        @Size(max = 1000)
        @Schema(description = "Автоматические мысли, возникшие в ситуации")
        String thoughtsText,

        @NotNull
        @Size(min = 1, max = 10)
        @Schema(description = "Набор тегов-эмоций, связанных с записью")
        Set<String> emotionTags,

        @NotNull
        @Size(max = 10)
        @Schema(description = "Набор тегов-активностей или контекста")
        Set<String> activityTags
) {}