package com.example.auth.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record AuthResponse(
        @Schema(description = "Токен доступа (Access Token)")
        String accessToken,

        @Schema(description = "Информация о пользователе")
        UserDto user
) {}