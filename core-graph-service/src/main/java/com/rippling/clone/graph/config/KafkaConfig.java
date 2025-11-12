package com.rippling.clone.graph.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import static com.rippling.clone.shared.constants.EventTopics.*;

/**
 * Kafka configuration for the Core Graph Service.
 * Creates all required topics on startup.
 */
@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic employeeEventsTopic() {
        return TopicBuilder.name(EMPLOYEE_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic deviceEventsTopic() {
        return TopicBuilder.name(DEVICE_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic appEventsTopic() {
        return TopicBuilder.name(APP_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic policyEventsTopic() {
        return TopicBuilder.name(POLICY_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
