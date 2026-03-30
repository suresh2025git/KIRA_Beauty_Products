package com.kira.notification.repository;

import com.kira.notification.model.EmailTemplate;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface EmailTemplateRepository extends MongoRepository<EmailTemplate,String> {

        Optional<EmailTemplate> findByEventType(String eventType);


}