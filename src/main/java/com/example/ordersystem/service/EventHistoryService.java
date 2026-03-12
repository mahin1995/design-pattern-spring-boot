package com.example.ordersystem.service;

import com.example.ordersystem.domain.EventHistoryEntry;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Service;

@Service
public class EventHistoryService {

    private final Map<Long, List<EventHistoryEntry>> history = new ConcurrentHashMap<>();

    public void record(Long orderId, String listenerName, String message) {
        history.computeIfAbsent(orderId, ignored -> new CopyOnWriteArrayList<>())
                .add(new EventHistoryEntry(listenerName, message, Instant.now()));
    }

    public List<EventHistoryEntry> getByOrderId(Long orderId) {
        return history.getOrDefault(orderId, List.of());
    }

    public void clear() {
        history.clear();
    }
}

