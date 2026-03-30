package com.kira.notification.service;

import com.kira.notification.model.NotificationHistory;
import com.kira.notification.repository.NotificationHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationHistoryService {

    private final NotificationHistoryRepository repository;

    public void saveNotification(String userId, String email, String type, String status) {

        NotificationHistory history = new NotificationHistory();
        history.setUserId(userId);
        history.setEmail(email);
        history.setType(type);
        history.setStatus(status);
        history.setTimestamp(Instant.now());

        repository.save(history);
    }

    public List<NotificationHistory> getUserNotifications(String userId) {
        return repository.findByUserId(userId);
    }
}