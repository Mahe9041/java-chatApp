package com.chatapp.server.controller;

import com.chatapp.server.entity.mongo.Message;
import com.chatapp.server.repository.mongo.MessageRepository;
import com.chatapp.server.service.MessageService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageRepository messageRepository;
    private final MessageService messageService;

    public MessageController(MessageRepository messageRepository, MessageService messageService) {
        this.messageRepository = messageRepository;
        this.messageService = messageService;
    }

    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<Page<Message>> getMessages(
            @PathVariable String conversationId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {
            
        Page<Message> messages = messageRepository.findByConversationIdOrderBySeqDesc(
            conversationId, 
            PageRequest.of(page, size)
        );
        return ResponseEntity.ok(messages);
    }
    
    @PostMapping
    public ResponseEntity<Message> sendMessage(@RequestBody Message message) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth != null && auth.getPrincipal() instanceof String) {
            message.setSenderId((String) auth.getPrincipal());
        }
        Message saved = messageService.saveOriginalMessage(message);
        return ResponseEntity.ok(saved);
    }
}
