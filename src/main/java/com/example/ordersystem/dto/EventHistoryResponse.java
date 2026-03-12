package com.example.ordersystem.dto;

import java.util.List;

public record EventHistoryResponse(
        Long orderId,
        List<EventHistoryEntryResponse> events
) {
}

