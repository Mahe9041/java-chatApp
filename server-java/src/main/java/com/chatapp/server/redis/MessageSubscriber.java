package com.chatapp.server.redis;

import com.chatapp.server.entity.mongo.Message;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Component;

@Component
public class MessageSubscriber implements MessageListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper objectMapper;

    public MessageSubscriber(SimpMessagingTemplate messagingTemplate, ObjectMapper objectMapper) {
        this.messagingTemplate = messagingTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void onMessage(org.springframework.data.redis.connection.Message message, byte[] pattern) {
        try {
            String json = new String(message.getBody());
            Message msg = objectMapper.readValue(json, Message.class);
            
            // Broadcast over standard STOMP queue mapped by conversationId
            messagingTemplate.convertAndSend("/topic/conversations/" + msg.getConversationId(), msg);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
