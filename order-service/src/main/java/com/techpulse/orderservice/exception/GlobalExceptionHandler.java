package com.techpulse.orderservice.exception;

import com.techpulse.orderservice.dto.ApiResponse;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RemoteServiceUnavailableException.class)
    public ResponseEntity<?> handleServiceUnavailable(
            RemoteServiceUnavailableException ex
    ){
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ApiResponse.error("Service Unavailable",ex.getMessage()));
    }
}
