package com.nibedita.vida.controller;

import com.nibedita.vida.entity.AccessRequest;
import com.nibedita.vida.service.AccessRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/access-requests")
@CrossOrigin(
    origins = {
        "https://nibedita789.github.io",
        "https://diamondnibedita.netlify.app"
    },
    allowCredentials = "true"
)
public class AccessRequestController {

    private final AccessRequestService service;

    public AccessRequestController(AccessRequestService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> createRequest(@RequestBody Map<String, Object> body) {
        Object visitorIdValue = body.get("visitorId");
        Object reasonValue = body.get("reason");

        if (!(visitorIdValue instanceof Number)) {
            throw new IllegalArgumentException("Valid visitorId is required");
        }
        if (!(reasonValue instanceof String)) {
            throw new IllegalArgumentException("Reason is required");
        }

        Long visitorId = ((Number) visitorIdValue).longValue();
        String reason = (String) reasonValue;

        AccessRequest saved = service.createRequest(visitorId, reason);

        return Map.of(
                "success", true,
                "message", "Your private access request has been submitted.",
                "requestId", saved.getId(),
                "status", saved.getStatus()
        );
    }
}
