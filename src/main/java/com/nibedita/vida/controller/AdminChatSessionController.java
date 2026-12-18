package com.nibedita.vida.controller;

import com.nibedita.vida.entity.ChatSession;
import com.nibedita.vida.repository.ChatSessionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/chat-sessions")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminChatSessionController {

    private final ChatSessionRepository chatSessionRepository;

    public AdminChatSessionController(ChatSessionRepository chatSessionRepository) {
        this.chatSessionRepository = chatSessionRepository;
    }

    @GetMapping
    public List<ChatSession> getAllChatSessions() {
        return chatSessionRepository.findAll();
    }
}
