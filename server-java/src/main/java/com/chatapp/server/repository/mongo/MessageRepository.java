package com.chatapp.server.repository.mongo;

import com.chatapp.server.entity.mongo.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MessageRepository extends MongoRepository<Message, String> {
    Page<Message> findByConversationIdOrderBySeqDesc(String conversationId, Pageable pageable);
    List<Message> findByConversationId(String conversationId);
}
