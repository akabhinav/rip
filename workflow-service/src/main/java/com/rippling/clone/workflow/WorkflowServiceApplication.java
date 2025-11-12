package com.rippling.clone.workflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Workflow Service - No-code Automation Engine.
 *
 * Features:
 * - Event-based triggers (subscribes to all graph events)
 * - Schedule-based triggers (cron)
 * - Webhook-based triggers
 * - Visual workflow builder
 * - If/Then/Else logic
 * - Approval workflows
 */
@SpringBootApplication
@EnableKafka
public class WorkflowServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(WorkflowServiceApplication.class, args);
    }
}
