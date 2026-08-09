package com.spendwise_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class UnauthorizedExpenseAccessException extends RuntimeException {
    public UnauthorizedExpenseAccessException(String message) {
        super(message);
    }
}
