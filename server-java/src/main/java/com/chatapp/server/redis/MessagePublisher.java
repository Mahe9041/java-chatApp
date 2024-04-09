package com.chatapp.server.redis;

import com.chatapp.server.entity.mongo.Message;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class MessagePublisher {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public MessagePublisher(RedisTemplate<String, Object> redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public void publish(Message message) {
        try {
            String json = objectMapper.writeValueAsString(message);
            redisTemplate.convertAndSend("chat_message_topic", json);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }
}
