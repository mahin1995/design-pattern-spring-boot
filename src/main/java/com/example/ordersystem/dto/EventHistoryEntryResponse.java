package com.example.ordersystem.dto;

import java.time.Instant;

public record EventHistoryEntryResponse(
        String listenerName,
        String message,
        Instant occurredAt
) {
}

