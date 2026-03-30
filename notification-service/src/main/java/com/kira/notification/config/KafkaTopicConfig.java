package com.kira.notification.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic emailOtpTopic() {
        return TopicBuilder.name("email-otp-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic mobileOtpTopic() {
        return TopicBuilder.name("mobile-otp-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic vendorStatusChangedTopic() {
        return TopicBuilder.name("vendor-status-changed-topic")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
