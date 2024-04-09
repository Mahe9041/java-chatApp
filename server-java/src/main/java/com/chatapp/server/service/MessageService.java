package com.chatapp.server.service;

import com.chatapp.server.entity.mongo.Message;
import com.chatapp.server.repository.mongo.MessageRepository;
import com.chatapp.server.redis.MessagePublisher;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final MessagePublisher messagePublisher;

    public MessageService(MessageRepository messageRepository, MessagePublisher messagePublisher) {
        this.messageRepository = messageRepository;
        this.messagePublisher = messagePublisher;
    }

    public Message saveOriginalMessage(Message message) {
        message.setCreatedAt(LocalDateTime.now());
        message.setUpdatedAt(LocalDateTime.now());
        // Simulating the DB Sequence Generator Logic from the Monolith
        message.setSeq((int)(Math.random() * 10000));
        
        Message saved = messageRepository.save(message);
        
        // Push notification logic / pubsub into REDIS
        messagePublisher.publish(saved);
        
        return saved;
    }
}
