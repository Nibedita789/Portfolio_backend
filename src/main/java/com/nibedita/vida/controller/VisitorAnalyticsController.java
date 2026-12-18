package com.nibedita.vida.controller;

import com.nibedita.vida.entity.VisitorAnalytics;
import com.nibedita.vida.service.VisitorAnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "https://nibedita789.github.io")
public class VisitorAnalyticsController {

    private final VisitorAnalyticsService service;

    public VisitorAnalyticsController(VisitorAnalyticsService service) {
        this.service = service;
    }

    @PostMapping
    public Map<String, Object> recordEvent(
            @RequestBody VisitorAnalytics event) {

        service.recordEvent(event);

        return Map.of(
                "success", true,
                "message", "Analytics event recorded successfully"
        );
    }
}
