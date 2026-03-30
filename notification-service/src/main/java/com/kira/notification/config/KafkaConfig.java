//package com.kira.notification.config;
//
//
//import org.apache.kafka.clients.consumer.ConsumerConfig;
//import org.apache.kafka.common.serialization.StringDeserializer;
//import org.microservices.common.events.EmailOtpEvent;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.kafka.annotation.EnableKafka;
//import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
//import org.springframework.kafka.core.*;
//import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
//import org.springframework.kafka.support.serializer.JsonDeserializer;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@EnableKafka
//@Configuration
//public class KafkaConfig {
//
//    @Bean
//
//    public ConsumerFactory<String, EmailOtpEvent> consumerFactory() {
//
//        Map<String, Object> props = new HashMap<>();
//
//        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "10.10.20.180:9002");
//
//        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notification-group");
//
//        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
//
//        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
//
//        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
//
//        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, EmailOtpEvent.class);
//
//        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
//
//        return new DefaultKafkaConsumerFactory<>(props);
//
//    }
//
//    @Bean
//
//    public ConcurrentKafkaListenerContainerFactory<String, EmailOtpEvent> kafkaListenerContainerFactory() {
//
//        ConcurrentKafkaListenerContainerFactory<String, EmailOtpEvent> factory =
//
//                new ConcurrentKafkaListenerContainerFactory<>();
//
//        factory.setConsumerFactory(consumerFactory());
//
//        factory.setConcurrency(3);
//
//        return factory;
//
//    }
//
//}