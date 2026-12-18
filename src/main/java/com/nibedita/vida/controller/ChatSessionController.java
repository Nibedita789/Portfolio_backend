package com.nibedita.vida.controller;

import com.nibedita.vida.entity.ChatSession;
import com.nibedita.vida.service.ChatSessionService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat-sessions")
@CrossOrigin(origins = "https://nibedita789.github.io", allowCredentials = "true")
public class ChatSessionController {

    private final ChatSessionService service;

    public ChatSessionController(ChatSessionService service) {
        this.service = service;
    }

    @PostMapping
    public Map<String, String> createSession(
            @RequestBody(required = false) Map<String, Long> request) {

        ChatSession session;

        if (request != null && request.get("visitorId") != null) {
            session = service.createSession(request.get("visitorId"));
        } else {
            session = service.createSession();
        }

        return Map.of("sessionId", session.getSessionId());
    }
}
