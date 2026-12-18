package com.nibedita.vida.service;

import com.nibedita.vida.entity.VisitorAnalytics;
import com.nibedita.vida.repository.VisitorAnalyticsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitorAnalyticsService {

    private final VisitorAnalyticsRepository repository;

    public VisitorAnalyticsService(VisitorAnalyticsRepository repository) {
        this.repository = repository;
    }

    public VisitorAnalytics recordEvent(VisitorAnalytics event) {

        if (event == null
                || event.getEventType() == null
                || event.getEventType().isBlank()) {
            throw new IllegalArgumentException(
                    "Analytics event type is required"
            );
        }

        String eventType = event.getEventType().trim();

        if (eventType.length() > 100) {
            throw new IllegalArgumentException(
                    "Event type cannot exceed 100 characters"
            );
        }

        if (event.getPagePath() != null
                && event.getPagePath().length() > 500) {
            throw new IllegalArgumentException(
                    "Page path cannot exceed 500 characters"
            );
        }

        event.setEventType(eventType);

        if (event.getPagePath() != null) {
            event.setPagePath(event.getPagePath().trim());
        }

        return repository.save(event);
    }

    public List<VisitorAnalytics> getAllEvents() {
        return repository.findAll();
    }
}
