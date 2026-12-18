package com.nibedita.vida.service;

import com.nibedita.vida.entity.ChatMessage;
import com.nibedita.vida.entity.ChatSession;
import com.nibedita.vida.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatMessageService {

    private final ChatMessageRepository repository;
    private final ChatSessionService sessionService;

    public ChatMessageService(
            ChatMessageRepository repository,
            ChatSessionService sessionService) {
        this.repository = repository;
        this.sessionService = sessionService;
    }

    public ChatMessage saveMessage(
            String sessionId, String role, String content) {

        ChatSession session = sessionService.getSession(sessionId);

        ChatMessage message = new ChatMessage();
        message.setSession(session);
        message.setVisitor(session.getVisitor());
        message.setRole(role);
        message.setContent(content);

        return repository.save(message);
    }

    public List<ChatMessage> getChatHistory(String sessionId) {
        return repository.findBySession_SessionIdOrderByCreatedAtAsc(sessionId);
    }
}
