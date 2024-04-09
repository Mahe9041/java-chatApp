package com.chatapp.server.entity.mongo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

@Data
@Document(collection = "messages")
@CompoundIndexes({
    @CompoundIndex(name = "conv_seq_idx", def = "{'conversationId': 1, 'seq': -1}"),
    @CompoundIndex(name = "conv_client_idx", def = "{'conversationId': 1, 'clientMsgId': 1}", unique = true)
})
public class Message {
    @Id
    private String id;
    private String conversationId;
    private String senderId;
    private Integer seq;
    private String clientMsgId;
    private String type; // text, image, audio, video, document, system
    private MessageContent content;
    private String replyTo;
    private List<Reaction> reactions;
    private Map<String, String> deliveryStatus;
    private LocalDateTime editedAt;
    private LocalDateTime deletedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class MessageContent {
        private String text;
        private String url;
        private String mimeType;
        private Long fileSize;
        private Integer durationSec;
        private String blurhash;
        private String originalName;
    }

    @Data
    public static class Reaction {
        private String emoji;
        private List<String> userIds;
    }
}
