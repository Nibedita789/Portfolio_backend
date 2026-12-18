package com.nibedita.vida.service;

import com.nibedita.vida.entity.ChatSession;
import com.nibedita.vida.entity.Visitor;
import com.nibedita.vida.repository.ChatSessionRepository;
import com.nibedita.vida.repository.VisitorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ChatSessionService {

    private final ChatSessionRepository repository;
    private final VisitorRepository visitorRepository;

    public ChatSessionService(
            ChatSessionRepository repository,
            VisitorRepository visitorRepository) {
        this.repository = repository;
        this.visitorRepository = visitorRepository;
    }

    public ChatSession createSession() {
        ChatSession session = new ChatSession();
        session.setSessionId(UUID.randomUUID().toString());
        return repository.save(session);
    }

    public ChatSession createSession(Long visitorId) {
        Visitor visitor = visitorRepository.findById(visitorId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Visitor not found"));

        ChatSession session = new ChatSession();
        session.setSessionId(UUID.randomUUID().toString());
        session.setVisitor(visitor);

        return repository.save(session);
    }

    public ChatSession getSession(String sessionId) {
        ChatSession session = repository.findBySessionId(sessionId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Session not found"));

        session.setLastActiveAt(LocalDateTime.now());
        return repository.save(session);
    }
}
