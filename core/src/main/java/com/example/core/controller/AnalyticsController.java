package com.example.core.controller;

import com.example.auth.security.entity.UserEntity;
import com.example.core.dto.AnalyticsSummaryDto;
import com.example.core.dto.InsightDto;
import com.example.core.service.AnalyticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@Tag(name = "Аналитика", description = "API для получения инсайтов и статистики")
@SecurityRequirement(name = "bearerAuth")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/summary")
    @Operation(summary = "Получить краткую аналитическую сводку",
            description = "Возвращает общее количество записей, средний балл и краткий список обнаруженных паттернов.")
    public ResponseEntity<AnalyticsSummaryDto> getAnalyticsSummary(
            @AuthenticationPrincipal UserEntity currentUser) {
        AnalyticsSummaryDto summary = analyticsService.getAnalyticsSummary(currentUser);
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/insights")
    @Operation(summary = "Получить детальный список инсайтов и паттернов",
            description = "Возвращает полный список обнаруженных паттернов с описаниями, рекомендациями и записями-примерами.")
    public ResponseEntity<List<InsightDto>> getDetailedInsights(
            @AuthenticationPrincipal UserEntity currentUser) {
        List<InsightDto> insights = analyticsService.getDetailedInsights(currentUser);
        return ResponseEntity.ok(insights);
    }
}