package com.kira.notification.service;

import com.kira.notification.model.EmailTemplate;
import com.kira.notification.model.NotificationRetry;
import com.kira.notification.repository.NotificationRetryRepository;
import com.kira.notification.util.TemplateParser;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

//    private final EmailTemplateRepository templateRepository;

      private final TemplateService templateService;

    private final NotificationHistoryService historyService;
    private final NotificationRetryRepository retryRepository;

    // ---------------- OTP EMAIL ----------------
    public void sendEmail(String to, String name, String otp) {

        try {

//            EmailTemplate template = templateRepository
//                    .findByEventType("OTP_EVENT")
//                    .orElseThrow(() -> new RuntimeException("Template not found"));

            EmailTemplate template = templateService.getTemplate("OTP_EVENT");

            String body = template.getBody()
                    .replace("{{name}}", name)
                    .replace("{{otp}}", otp);

            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(template.getSubject());
            helper.setText(body, true);

            ClassPathResource logo = new ClassPathResource("static/logo.png");
            helper.addInline("logoImage", logo);

            mailSender.send(message);

            historyService.saveNotification(
                    name,
                    to,
                    "EMAIL",
                    "SENT"
            );

        } catch (Exception e) {

            historyService.saveNotification(
                    name,
                    to,
                    "EMAIL",
                    "FAILED"
            );

            NotificationRetry retry = new NotificationRetry();

            retry.setEmail(to);
            retry.setEventType("OTP_EVENT");

            retry.setRetryCount(0);
            retry.setMaxRetry(3);

            retry.setCreatedAt(Instant.now());

            retryRepository.save(retry);

            throw new RuntimeException("Failed to send email", e);
        }
    }

    // ---------------- GENERIC EMAIL ----------------
    public void sendGenericEmail(String eventType,
                                 String to,
                                 Map<String, Object> data) {

        try {

            // 1. Fetch template from MongoDB
            EmailTemplate template = templateService.getTemplate(eventType);

            // 2. Parse template variables
            String subject = TemplateParser.parse(template.getSubject(), data);
            String body = TemplateParser.parse(template.getBody(), data);

            // 3. Create email
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true);

            // 4. Add logo
            ClassPathResource logo =
                    new ClassPathResource("static/logo.png");
            helper.addInline("logoImage", logo);

            // 5. Send email
            mailSender.send(message);

            historyService.saveNotification(
                    data.getOrDefault("name","SYSTEM").toString(),
                    to,
                    "EMAIL",
                    "SENT"
            );

        } catch (Exception e) {

            historyService.saveNotification(
                    data.getOrDefault("name","SYSTEM").toString(),
                    to,
                    "EMAIL",
                    "FAILED"
            );

            NotificationRetry retry = new NotificationRetry();

            retry.setEmail(to);
            retry.setEventType(eventType);
            retry.setData(data);

            retry.setRetryCount(0);
            retry.setMaxRetry(3);

            retry.setCreatedAt(Instant.now());

            retryRepository.save(retry);

            throw new RuntimeException("Failed to send generic email", e);
        }
    }
}