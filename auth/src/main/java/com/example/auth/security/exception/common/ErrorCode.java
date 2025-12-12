package com.example.auth.security.exception.common;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    USER_NOT_FOUND("User not found", "User not found with passed username=%s."),
    USER_ALREADY_EXISTS("User already exists", "User with username=%s already exists."),
    AUTHENTICATION_ERROR("Authentication error", "Authentication error."),
    REGISTRATION_ERROR("Registration error", "Registration error."),
    REFRESH_TOKEN_IS_MISSING("Refresh token is missing", "Refresh token is missing."),
    REFRESH_TOKEN_IS_INVALID("Refresh token is invalid", "Refresh token is invalid."),
    TOKEN_UPDATE_ERROR("Token update error", "Token update error."),
    ENTRY_NOT_FOUND("Entry not found", "Entry with id=%s not found."),
    PATTERN_NOT_FOUND("Pattern not found", "Pattern with id=%s not found.");


    private final String description;
    private final String detail;

    public ServiceError toServiceError(Object... args) {
        return ServiceError.builder()
                .errorCode(this.name())
                .description(this.description)
                .detail(String.format(this.detail, args))
                .build();
    }
}
