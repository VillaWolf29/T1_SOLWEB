package com.t1.exception;


import java.time.LocalDateTime;

public record ProveedorErrorRecord(
        LocalDateTime dateTime,
        String message,
        String details
) {
}
