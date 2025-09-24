package com.t1.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestController
public class ResponseExceptionHandler {

    @ExceptionHandler(ModelNotFoundException_2.class)
    public ResponseEntity<ProductoErrorRecord> handleModelNotFoundException(ModelNotFoundException_2 ex, WebRequest request) {
        ProductoErrorRecord err = new ProductoErrorRecord(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }
    public ResponseEntity<ProductoErrorRecord> handleModelNotFoundException(ModelNotFoundException ex, WebRequest request) {

        ProductoErrorRecord err = new ProductoErrorRecord(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }
}
