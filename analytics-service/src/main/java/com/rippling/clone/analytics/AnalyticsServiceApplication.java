package com.rippling.clone.analytics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Analytics Service - BI and Reporting Platform.
 *
 * Features:
 * - Consumes all events from Kafka and indexes to Elasticsearch
 * - Pre-built reports (headcount, turnover, costs)
 * - Custom report builder
 * - Real-time dashboards
 */
@SpringBootApplication
@EnableKafka
public class AnalyticsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AnalyticsServiceApplication.class, args);
    }
}
