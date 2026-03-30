package com.kira.notification.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j; // 1. Added for logging
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j // 2. Added annotation
@Service
@RequiredArgsConstructor
public class SmsService {

    private final NotificationHistoryService historyService;

    @Value("${twilio.account-sid}")
    private String accountSid;

    @Value("${twilio.auth-token}")
    private String authToken;

    @Value("${twilio.phone-number}")
    private String fromPhoneNumber;

    @PostConstruct
    public void init() {
        log.info("Initializing Twilio with SID: {}", accountSid);
        Twilio.init(accountSid, authToken);
    }

    public void sendSms(String to, String body, String userId) {
        try {
            log.info("Attempting to send SMS to: {} from: {}", to, fromPhoneNumber);

            Message message = Message.creator(
                    new PhoneNumber(to),
                    new PhoneNumber(fromPhoneNumber),
                    body
            ).create();

            // 3. Log the status and SID from Twilio
            log.info("Twilio Request Successful! SID: {}, Status: {}", message.getSid(), message.getStatus());

            historyService.saveNotification(userId, to, "SMS", "SENT");

        } catch (Exception e) {
            // 4. This will print the EXACT reason in your IntelliJ Console
            log.error("TWILIO ERROR: Failed to send SMS to {}. Reason: {}", to, e.getMessage());

            historyService.saveNotification(userId, to, "SMS", "FAILED");
        }
    }
}