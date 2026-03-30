package com.kira.notification.consumer;

import com.kira.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.microservices.common.events.VendorRegisterEvent;
import org.microservices.common.topics.KafkaTopics;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class VendorRegisterConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = KafkaTopics.VENDOR_REGISTRATION_TOPIC,
    groupId = "notification-group")
    public void consume(VendorRegisterEvent event) {

        Map<String, Object> data = Map.of(
                "businessName", event.getBusinessName(),
                "email", event.getEmail(),
                "phone", event.getPhone(),
                "gstNumber", event.getGstNumber()
        );

        emailService.sendGenericEmail(
                "VENDOR_REGISTER_EVENT",
                event.getEmail(),
                data
        );
    }
}