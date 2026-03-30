package com.kira.notification.consumer;

import com.kira.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.microservices.common.events.VendorStatusChangedEvent;
import org.microservices.common.topics.KafkaTopics;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class VendorStatusConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = KafkaTopics.VENDOR_STATUS_TOPIC , groupId = "notification-group")
    public void consume(VendorStatusChangedEvent event) {

        Map<String, Object> data = Map.of(
                "businessName", event.getBusinessName(),
                "newStatus", event.getNewStatus(),
                "oldStatus", event.getOldStatus()
        );

        // 🔥 dynamic event type based on status
        String eventType = "VENDOR_" + event.getNewStatus();

        emailService.sendGenericEmail(
                eventType,
                event.getEmail(),
                data
        );
    }
}