package com.user_service.user_service.exception;

import org.springframework.http.HttpStatus;

public class TransactionsAPIException extends RuntimeException{
    private HttpStatus status;
    private String message;

    public TransactionsAPIException(HttpStatus status, String message){
        super(message);
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
