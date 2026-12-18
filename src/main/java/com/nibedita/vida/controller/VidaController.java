package com.nibedita.vida.controller;

import com.nibedita.vida.entity.ChatSession;
import com.nibedita.vida.service.VidaAiService;
import com.nibedita.vida.service.ChatMessageService;
import com.nibedita.vida.service.ChatSessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vida")
@CrossOrigin(origins = {
    "https://nibedita789.github.io",
    "https://diamondnibedita.netlify.app"
}, allowCredentials = "true")
public class VidaController {

    private final VidaAiService vidaAiService;
    private final ChatMessageService chatMessageService;
    private final ChatSessionService chatSessionService;

    public VidaController(
        VidaAiService vidaAiService,
        ChatMessageService chatMessageService,
        ChatSessionService chatSessionService
    ) {
        this.vidaAiService = vidaAiService;
        this.chatMessageService = chatMessageService;
        this.chatSessionService = chatSessionService;
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "Vida AI Backend is running successfully!";
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String sessionId = request.sessionId();

        if (sessionId == null || sessionId.isBlank()) {
            ChatSession session = chatSessionService.createSession();
            sessionId = session.getSessionId();
        }

        chatMessageService.saveMessage(
            sessionId, "USER", request.message()
        );

        String answer = vidaAiService.generateResponse(
            request.message()
        );

        chatMessageService.saveMessage(
            sessionId, "ASSISTANT", answer
        );

        return new ChatResponse(sessionId, answer);
    }

    public record ChatRequest(String sessionId, String message) {}

    public record ChatResponse(String sessionId, String answer) {}
}
