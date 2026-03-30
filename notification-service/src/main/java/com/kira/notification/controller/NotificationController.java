package com.kira.notification.controller;

import com.kira.notification.dto.NotificationEvent;
import com.kira.notification.model.EmailTemplate;
import com.kira.notification.model.NotificationHistory;
import com.kira.notification.service.NotificationHistoryService;
import com.kira.notification.service.NotificationService;
import com.kira.notification.service.TemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    private final TemplateService templateService;
    private final NotificationHistoryService historyService;

    // Send notification
    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationEvent event) {

        notificationService.processEvent(event);

        return ResponseEntity.ok("Email sent successfully");
    }

    // Create email template
    @PostMapping("/templates")
    public ResponseEntity<EmailTemplate> createTemplate(@RequestBody EmailTemplate template) {

        return ResponseEntity.ok(templateService.saveTemplate(template));
    }

    // Get all templates
    @GetMapping("/templates")
    public ResponseEntity<List<EmailTemplate>> getTemplates() {

        return ResponseEntity.ok(templateService.getAllTemplates());
    }

    // Get notification history for a user
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<NotificationHistory>> getUserNotifications(
            @PathVariable String userId) {

        return ResponseEntity.ok(historyService.getUserNotifications(userId));
    }
}