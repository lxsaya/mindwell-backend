package com.example.core.dto;

import com.example.core.enums.TagType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

public record TagDto(
        @Schema(description = "Уникальный идентификатор тега")
        UUID id,

        @Schema(description = "Название тега")
        String name,

        @Schema(description = "Тип тега (EMOTION или ACTIVITY)")
        TagType tagType
) {}