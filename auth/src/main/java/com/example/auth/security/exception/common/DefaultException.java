package com.example.auth.security.exception.common;

public class DefaultException extends ServiceException {
    public DefaultException(ErrorCode errorCode, Object... args) {
        super(errorCode.getDescription(), errorCode.toServiceError(args));
    }

    public DefaultException(String message, ErrorCode errorCode, Object... args) {
        super(message, errorCode.toServiceError(args));
    }
}
