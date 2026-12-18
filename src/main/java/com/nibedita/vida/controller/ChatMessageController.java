package com.nibedita.vida.controller;

import com.nibedita.vida.dto.ChatMessageRequest;
import com.nibedita.vida.dto.ChatMessageResponse;
import com.nibedita.vida.entity.ChatMessage;
import com.nibedita.vida.service.ChatMessageService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat-history")
@CrossOrigin(origins = "https://nibedita789.github.io")
public class ChatMessageController {

    private final ChatMessageService service;

    public ChatMessageController(ChatMessageService service) {
        this.service = service;
    }

    @PostMapping("/{sessionId}")
    public ChatMessageResponse saveMessage(
            @PathVariable String sessionId,
            @Valid @RequestBody ChatMessageRequest request) {

        ChatMessage saved = service.saveMessage(
                sessionId,
                request.getRole(),
                request.getContent()
        );

        return toResponse(saved);
    }

    @GetMapping("/{sessionId}")
    public List<ChatMessageResponse> getHistory(
            @PathVariable String sessionId) {

        return service.getChatHistory(sessionId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ChatMessageResponse toResponse(ChatMessage message) {
        return new ChatMessageResponse(
                message.getId(),
                message.getRole(),
                message.getContent(),
                message.getCreatedAt()
        );
    }
}
