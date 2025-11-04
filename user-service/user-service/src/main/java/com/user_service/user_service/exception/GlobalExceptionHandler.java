package com.user_service.user_service.exception;

import com.user_service.user_service.common.ResponseData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle spesific exception (e.g., ResourceNotFoundException)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseData<?>> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request){
        ResponseData<?> response = new ResponseData<>();
        response.setStatus(false);
        response.getMessages().add(ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // Handle global exception (e.g., NullPointerException, IllegalArgumentException)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseData<?>> handlerGlobalException(Exception ex, WebRequest request){
        ResponseData<?> response = new ResponseData<>();
        response.setStatus(false);
        response.getMessages().add("An unexpected error occurred: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Handle validation exception (e.g., MethodArgumentNotValidException)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseData<?>> handleValidationException(MethodArgumentNotValidException ex) {
        ResponseData<?> response = new ResponseData<>();
        response.setStatus(false);

        // Extract validation error messages
        ex.getBindingResult().getFieldErrors().forEach(error -> response.getMessages().add(error.getDefaultMessage()));

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

}
