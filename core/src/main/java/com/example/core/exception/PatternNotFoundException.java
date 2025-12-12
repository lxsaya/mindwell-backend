package com.example.core.exception;

import com.example.auth.security.exception.common.DefaultException;
import com.example.auth.security.exception.common.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PatternNotFoundException extends DefaultException {
    public PatternNotFoundException(UUID cognitiveDistortionId) {
        super(ErrorCode.PATTERN_NOT_FOUND, cognitiveDistortionId);
    }
}