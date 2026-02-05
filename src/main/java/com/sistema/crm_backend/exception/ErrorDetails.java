package com.sistema.crm_backend.exception;

import java.time.LocalDateTime;

// 'record' es una característica moderna de Java (perfecta para DTOs simples)
public record ErrorDetails(
        LocalDateTime timestamp,
        String message,
        String details
) {}
