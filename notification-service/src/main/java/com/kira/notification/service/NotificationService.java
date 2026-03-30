package com.kira.notification.service;

import com.kira.notification.dto.NotificationEvent;
import com.kira.notification.model.EmailTemplate;
import com.kira.notification.util.TemplateParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final TemplateService templateService;

    private final EmailService emailService;
    private final SmsService smsService;

    public void processEvent(NotificationEvent event) {

//        EmailTemplate template = templateService.getTemplate(event.getEventType());
//
//        String subject = TemplateParser.parse(template.getSubject(), event.getData());
//
//        String body = TemplateParser.parse(template.getBody(), event.getData());

//        emailService.sendEmail(event.getEmail(), subject, body);

        emailService.sendGenericEmail(
                event.getEventType(),
                event.getEmail(),
                event.getData()
        );

        // 2. Send SMS (ADD THIS)
        if (event.getData() != null && event.getData().get("phoneNumber") != null) {

            String phone = event.getData().get("phoneNumber").toString();

            // We need message body → so reuse template
            EmailTemplate template = templateService.getTemplate(event.getEventType());

            String body = TemplateParser.parse(template.getBody(), event.getData());

            smsService.sendSms(phone, body, phone);
        }
    }
}