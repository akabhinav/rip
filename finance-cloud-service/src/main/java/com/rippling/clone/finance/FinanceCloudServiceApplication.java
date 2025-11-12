package com.rippling.clone.finance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Finance Cloud Service - Comprehensive Finance Management Platform.
 *
 * Modules:
 * - Expense Management: Receipt capture, policy enforcement, approvals
 * - Corporate Cards: Real-time controls, reconciliation
 * - Bill Pay (AP): Invoice capture, PO matching, global payments
 */
@SpringBootApplication
@EnableKafka
public class FinanceCloudServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(FinanceCloudServiceApplication.class, args);
    }
}
