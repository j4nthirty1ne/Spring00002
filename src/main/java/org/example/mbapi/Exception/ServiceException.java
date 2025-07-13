package org.example.mbapi.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ServiceException {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleServiceException(ResponseStatusException e) {

        ErrorResponse<?> error = ErrorResponse.builder()
                .message("Service Business Error")
                .code(e.getStatusCode().value())
                .timeStamp(LocalDateTime.now())
                .details(e.getMessage())
                .build();

        return ResponseEntity
                .status(error.code())
                .body(error);
    }
}