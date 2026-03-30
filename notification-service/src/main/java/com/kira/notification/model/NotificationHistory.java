package com.kira.notification.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "notification_history")
public class NotificationHistory {

    @Id
    private String id;

    @Indexed
    private String userId;

    private String email;
    private String type;
    private String status;

    // Use Instant to store UTC timestamp
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss", timezone = "Asia/Kolkata")
    private Instant timestamp;

}