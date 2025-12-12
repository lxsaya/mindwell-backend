package com.example.auth.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос на аутентификацию пользователя")
public record LoginRequest (
        @NotBlank
        @Schema(description = "Email пользователя")
        String email,
        @NotBlank
        @Schema(description = "Пароль пользователя")
        String password
){}