package com.kira.notification.consumer;

import com.kira.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.microservices.common.events.EmailOtpEvent;
import org.microservices.common.topics.KafkaTopics;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OtpEventConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = KafkaTopics.EMAIL_OTP_TOPIC, groupId = "notification-group")
    public void consume(EmailOtpEvent event) {

        System.out.println("Received OTP Event: " + event);

        emailService.sendEmail(
                event.getEmail(),
                event.getName(),
                event.getOtp()
        );
    }

}