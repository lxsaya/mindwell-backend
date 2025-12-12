package com.example.auth.security.exception.common;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceException extends RuntimeException {
    private final ServiceError serviceError;

    public ServiceException(String message, ServiceError serviceError) {
        super(message);
        this.serviceError = serviceError;
    }

    public ServiceException(String message, Throwable cause, ServiceError serviceError) {
        super(message, cause);
        this.serviceError = serviceError;
    }

    public ServiceException(Throwable cause, ServiceError serviceError) {
        super(cause);
        this.serviceError = serviceError;
    }

    public ServiceException(String message) {
        super(message);
        this.serviceError = null;
    }

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
        this.serviceError = null;
    }

    public ServiceException(Throwable cause) {
        super(cause);
        this.serviceError = null;
    }
}
