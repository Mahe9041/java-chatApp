package com.chatapp.server.repository.pg;

import com.chatapp.server.entity.pg.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepository extends JpaRepository<Conversation, String> {
}
