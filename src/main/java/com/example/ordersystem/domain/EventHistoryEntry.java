package com.example.ordersystem.domain;

import java.time.Instant;

public record EventHistoryEntry(String listenerName, String message, Instant occurredAt) {
}

