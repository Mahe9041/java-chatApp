package com.chatapp.server.repository.pg;

import com.chatapp.server.entity.pg.ConversationMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConversationMemberRepository extends JpaRepository<ConversationMember, String> {
    List<ConversationMember> findByUserId(String userId);
    List<ConversationMember> findByConversationId(String conversationId);
}
