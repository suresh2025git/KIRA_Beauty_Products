package com.kira.notification.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Data
@Document(collection = "notification_retry")
public class NotificationRetry {

    @Id
    private String id;

    private String email;
    private String eventType;
    private Map<String, Object> data;

    @Indexed
    private int retryCount;

    private int maxRetry;

    // TTL index: MongoDB will auto-delete after 1 day
    @Indexed(name = "retry_ttl", expireAfterSeconds = 86400)
    private Instant createdAt;

    public NotificationRetry() {
        this.retryCount = 0;
        this.createdAt = Instant.now();
        this.maxRetry = 3;
    }
}