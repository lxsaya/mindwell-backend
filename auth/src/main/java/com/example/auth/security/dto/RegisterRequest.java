package com.example.auth.security.dto;

import com.example.auth.security.ValidPassword;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Запрос на регистрацию нового пользователя")
@ValidPassword
public record RegisterRequest(
        @NotBlank
        @Schema(description = "Никнейм пользователя")
        String username,

        @NotBlank
        @Schema(description = "Email пользователя")
        String email,

        @NotBlank
        @Schema(description = "Пароль пользователя")
        String password

//        @NotBlank
//        @Schema(description = "Пароль пользователя")
//        String passwordRepeat
) {}
