package com.example.auth.security.dto;

import com.example.auth.security.Roles;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

public record UserDto(
        @Schema(description = "Уникальный идентификатор пользователя")
        UUID id,

        @Schema(description = "Имя пользователя")
        String username,

        @Schema(description = "Email пользователя")
        String email,

        @Schema(description = "Роль пользователя")
        Roles role
) {}