package com.kira.notification.repository;

import com.kira.notification.model.NotificationRetry;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface NotificationRetryRepository extends MongoRepository<NotificationRetry, String> {
    List<NotificationRetry> findByRetryCountLessThan(int retryCount, Pageable pageable);
}