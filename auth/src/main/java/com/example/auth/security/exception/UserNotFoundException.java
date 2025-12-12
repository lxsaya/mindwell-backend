package com.example.auth.security.exception;

import com.example.auth.security.exception.common.DefaultException;
import com.example.auth.security.exception.common.ErrorCode;

public class UserNotFoundException extends DefaultException {
    public UserNotFoundException(String username) {
        super(ErrorCode.USER_NOT_FOUND, username);
    }
}
