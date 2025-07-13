package org.example.mbapi.Exception;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ErrorResponse <T>(
        String message,
        Integer code,
        LocalDateTime timeStamp,
        T details
) {
}
