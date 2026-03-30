package com.kira.notification.repository;

import com.kira.notification.model.NotificationHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface NotificationHistoryRepository extends MongoRepository<NotificationHistory, String> {
    List<NotificationHistory> findByUserId(String userId);
}