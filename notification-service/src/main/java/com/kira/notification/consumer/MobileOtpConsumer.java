package com.kira.notification.consumer;

import com.kira.notification.service.SmsService;
import lombok.RequiredArgsConstructor;
import org.microservices.common.events.MobileOtpEvent;
import org.microservices.common.topics.KafkaTopics;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MobileOtpConsumer {

    private final SmsService smsService;

    @KafkaListener(topics = KafkaTopics.MOBILE_OTP_TOPIC, groupId = "notification-group")
    public void consume(MobileOtpEvent event) {

        System.out.println("Received Mobile OTP Event: " + event);

        String message = "Your OTP is: " + event.getOtp();

        smsService.sendSms(
                event.getPhoneNumber(),
                message,
                event.getPhoneNumber()

        );
    }
}