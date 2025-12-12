package com.example.auth.security.exception;

import com.example.auth.security.exception.common.DefaultException;
import com.example.auth.security.exception.common.ErrorCode;

public class UserAlreadyExistsException extends DefaultException {
    public UserAlreadyExistsException(String username) {
        super(ErrorCode.USER_ALREADY_EXISTS, username);
    }
}
