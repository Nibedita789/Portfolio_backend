package com.nibedita.vida.repository;

import com.nibedita.vida.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findBySession_SessionIdOrderByCreatedAtAsc(String sessionId);

}
