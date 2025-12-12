package com.example.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record AnalyticsSummaryDto(
        @Schema(description = "Общее количество сделанных записей")
        long totalEntries,

        @Schema(description = "Средний балл настроения за весь период")
        double averageMood,

        @Schema(description = "Список обнаруженных психоэмоциональных паттернов (краткая версия)")
        List<DetectedPatternDto> detectedPatterns,

        @Schema(description = "Прогнозы и рекомендации (тренды)")
        List<String> predictions
) {}