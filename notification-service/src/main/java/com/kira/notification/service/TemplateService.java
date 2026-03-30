package com.kira.notification.service;

import com.kira.notification.model.EmailTemplate;
import com.kira.notification.repository.EmailTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TemplateService {

    private final EmailTemplateRepository repository;

    public EmailTemplate getTemplate(String eventType) {

        return repository.findByEventType(eventType)
                .orElseGet(() -> createDefaultTemplate(eventType));
    }

    private EmailTemplate createDefaultTemplate(String eventType) {

        EmailTemplate template = new EmailTemplate();
        template.setEventType(eventType);
        template.setSubject("Notification from KIRA");
        template.setBody("Hello {{name}}, this is a notification for event: " + eventType);

        return repository.save(template);
    }

    public EmailTemplate saveTemplate(EmailTemplate template) {
        return repository.save(template);
    }

    public List<EmailTemplate> getAllTemplates() {
        return repository.findAll();
    }
}