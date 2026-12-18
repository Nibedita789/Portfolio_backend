package com.nibedita.vida.controller;

import com.nibedita.vida.entity.ChatMessage;
import com.nibedita.vida.service.ChatMessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/chat-history")
@CrossOrigin(
        origins = "https://nibedita789.github.io",
        allowCredentials = "true"
)
public class AdminChatHistoryController {

    private final ChatMessageService chatMessageService;

    public AdminChatHistoryController(ChatMessageService chatMessageService) {
        this.chatMessageService = chatMessageService;
    }

    @GetMapping("/{sessionId}")
    public List<ChatMessage> getChatHistory(
            @PathVariable String sessionId) {
        return chatMessageService.getChatHistory(sessionId);
    }
}
