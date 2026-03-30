package com.kira.notification.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "email_templates")
public class EmailTemplate {

    @Id
    private String id;

    private String eventType;

    private String subject;

    private String body;
}