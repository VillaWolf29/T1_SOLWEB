package com.t1.exception;

import java.time.LocalDateTime;

public record ProductoErrorRecord(
        LocalDateTime dateTime,
        String message,
        String details
) {
}
