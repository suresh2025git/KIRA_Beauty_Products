package com.kira.notification.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kira.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.microservices.common.events.VendorApprovedEvent;
import org.microservices.common.topics.KafkaTopics;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class VendorApprovedConsumer {

    private final EmailService emailService;
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = KafkaTopics.VENDOR_APPROVED_TOPIC,
            groupId = "notification-group"
    )
    public void consume(VendorApprovedEvent event) {

        // 🔥 Convert event → Map automatically
        Map<String, Object> data =
                objectMapper.convertValue(event, Map.class);

        emailService.sendGenericEmail(
                KafkaTopics.VENDOR_APPROVED_TOPIC,
                event.getEmail(),
                data
        );
    }
}