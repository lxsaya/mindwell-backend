package com.example.core.service;

import com.example.auth.security.entity.UserEntity;
import com.example.core.dto.AnalyticsSummaryDto;
import com.example.core.dto.DetectedPatternDto;
import com.example.core.dto.InsightDto;
import com.example.core.entity.InsightEntity;
import com.example.core.entity.JournalEntryEntity;
import com.example.core.entity.PatternEntity;
import com.example.core.enums.PatternType;
import com.example.core.enums.TagType;
import com.example.core.mapper.InsightMapper;
import com.example.core.repository.JournalEntryRepository;
import com.example.core.repository.PatternRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final JournalEntryRepository journalEntryRepository;
    private final PatternRepository patternRepository;
    private final InsightMapper insightMapper;

    private static final int MIN_ENTRIES_FOR_ANALYSIS = 5;
    private static final int MIN_CASES_FOR_PATTERN = 3;

    @Transactional(readOnly = true)
    public AnalyticsSummaryDto getAnalyticsSummary(UserEntity currentUser) {
        List<JournalEntryEntity> entries = journalEntryRepository.findByUser(currentUser).stream()
                .sorted(Comparator.comparing(JournalEntryEntity::getCreatedAt))
                .collect(Collectors.toList());

        if (entries.size() < MIN_ENTRIES_FOR_ANALYSIS) {
            return new AnalyticsSummaryDto(entries.size(), 0.0, List.of(), List.of());
        }

        long totalEntries = entries.size();
        double averageMood = entries.stream()
                .mapToInt(JournalEntryEntity::getMoodScore)
                .average().orElse(0.0);

        // Поиск паттернов
        List<InsightEntity> insights = detectPatterns(entries, currentUser);

        List<DetectedPatternDto> patternDtos = insights.stream()
                .map(insight -> new DetectedPatternDto(
                        insight.getId(),
                        insight.getTitle(),
                        insight.getExampleEntries().size()
                ))
                .collect(Collectors.toList());

        // Генерация прогнозов
        List<String> predictions = generatePredictions(entries, insights);

        return new AnalyticsSummaryDto(
                totalEntries,
                Math.round(averageMood * 10.0) / 10.0,
                patternDtos,
                predictions
        );
    }

    @Transactional(readOnly = true)
    public List<InsightDto> getDetailedInsights(UserEntity currentUser) {
        List<JournalEntryEntity> entries = journalEntryRepository.findByUser(currentUser);
        if (entries.size() < MIN_ENTRIES_FOR_ANALYSIS) {
            return List.of();
        }

        List<InsightEntity> detectedInsights = detectPatterns(entries, currentUser);

        detectedInsights.sort((a, b) -> {
            boolean aIsNeg = a.getPattern().getType() == PatternType.COGNITIVE_DISTORTION;
            boolean bIsNeg = b.getPattern().getType() == PatternType.COGNITIVE_DISTORTION;

            if (aIsNeg && !bIsNeg) return -1;
            if (!aIsNeg && bIsNeg) return 1;

            return b.getExampleEntries().size() - a.getExampleEntries().size();
        });

        return detectedInsights.stream()
                .map(insightMapper::toDto)
                .collect(Collectors.toList());
    }

    private List<InsightEntity> detectPatterns(List<JournalEntryEntity> entries, UserEntity user) {
        List<PatternEntity> allPatterns = patternRepository.findAll();
        List<InsightEntity> foundInsights = new ArrayList<>();

        for (PatternEntity pattern : allPatterns) {
            List<String> keywords = Arrays.asList(pattern.getKeywords().toLowerCase().split(","));

            // ЛОГИКА ДЛЯ ПОЗИТИВНЫХ ПАТТЕРНОВ
            if (pattern.getType() == PatternType.POSITIVE_PATTERN) {
                List<JournalEntryEntity> activityEntries = entries.stream()
                        .filter(e -> e.getTags().stream()
                                .anyMatch(tag -> tag.getTagType() == TagType.ACTIVITY &&
                                        keywords.contains(tag.getName().toLowerCase())))
                        .collect(Collectors.toList());

                if (activityEntries.size() >= 3) {
                    double avgMoodWith = activityEntries.stream().mapToInt(JournalEntryEntity::getMoodScore).average().orElse(0.0);

                    // Считаем настроение без этой активности
                    List<JournalEntryEntity> otherEntries = entries.stream()
                            .filter(e -> !activityEntries.contains(e))
                            .collect(Collectors.toList());

                    double avgMoodWithout = otherEntries.isEmpty() ? avgMoodWith :
                            otherEntries.stream().mapToInt(JournalEntryEntity::getMoodScore).average().orElse(0.0);

                    // Проверяем улучшение (improvement > 1)
                    if (avgMoodWith - avgMoodWithout > 1.0) {
                        String dynamicDesc = String.format("%s (%.1f/10 vs %.1f/10)",
                                pattern.getDescription(), avgMoodWith, avgMoodWithout);

                        foundInsights.add(InsightEntity.builder()
                                .user(user)
                                .pattern(pattern)
                                .title(pattern.getTitle())
                                .description(dynamicDesc)
                                .recommendation(pattern.getDefaultRecommendation())
                                .exampleEntries(new HashSet<>(activityEntries))
                                .build());
                    }
                }
            }
            // ЛОГИКА ДЛЯ НЕГАТИВНЫХ ПАТТЕРНОВ
            else if (pattern.getType() == PatternType.COGNITIVE_DISTORTION) {
                Set<JournalEntryEntity> matchingEntries = entries.stream()
                        .filter(entry -> {
                            String content = (entry.getThoughtsText() + " " + entry.getSituationText()).toLowerCase();
                            return keywords.stream().anyMatch(content::contains);
                        })
                        .collect(Collectors.toSet());

                if (matchingEntries.size() >= MIN_CASES_FOR_PATTERN) {
                    foundInsights.add(InsightEntity.builder()
                            .user(user)
                            .pattern(pattern)
                            .title(pattern.getTitle())
                            .description(pattern.getDescription())
                            .recommendation(pattern.getDefaultRecommendation())
                            .exampleEntries(matchingEntries)
                            .build());
                }
            }
        }
        return foundInsights;
    }

    private List<String> generatePredictions(List<JournalEntryEntity> entries, List<InsightEntity> patterns) {
        List<String> predictions = new ArrayList<>();

        // Предупреждение о негативных паттернах
        long negativeCount = patterns.stream()
                .filter(p -> p.getPattern().getType() == PatternType.COGNITIVE_DISTORTION)
                .count();

        if (negativeCount >= 2) {
            predictions.add("⚠️ Обнаружено несколько негативных мыслительных паттернов. Рекомендуется обратить на это внимание.");
        }

        // Тренд настроения (Сравниваем последние 7 дней с предыдущими 7)
        int n = entries.size();
        if (n >= 10) {
            List<JournalEntryEntity> lastWeek = entries.subList(Math.max(0, n - 7), n);
            List<JournalEntryEntity> prevWeek = entries.subList(Math.max(0, n - 14), Math.max(0, n - 7));

            double lastWeekMood = lastWeek.stream().mapToInt(JournalEntryEntity::getMoodScore).average().orElse(0.0);
            double prevWeekMood = prevWeek.stream().mapToInt(JournalEntryEntity::getMoodScore).average().orElse(0.0);

            if (!prevWeek.isEmpty()) {
                if (lastWeekMood < prevWeekMood - 1.5) {
                    predictions.add("📉 Ваше настроение снижается в последнее время. Возможно, стоит уделить внимание отдыху.");
                } else if (lastWeekMood > prevWeekMood + 1.5) {
                    predictions.add("📈 Ваше настроение улучшается! Продолжайте в том же духе.");
                }
            }
        }

        // Рекомендация активности (если настроение низкое и есть позитивный паттерн)
        List<JournalEntryEntity> recentEntries = entries.subList(Math.max(0, n - 5), n);
        boolean isMoodLowRecently = recentEntries.stream().anyMatch(e -> e.getMoodScore() <= 5);

        if (isMoodLowRecently) {
            patterns.stream()
                    .filter(p -> p.getPattern().getType() == PatternType.POSITIVE_PATTERN)
                    .findFirst()
                    .ifPresent(bestPattern -> {
                        predictions.add("💡 У вас низкое настроение? Попробуйте активность: \"" +
                                bestPattern.getTitle() + "\" - статистика показывает, что это вам помогает.");
                    });
        }

        return predictions;
    }
}