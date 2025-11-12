package com.rippling.clone.it;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * IT Cloud Service - Comprehensive IT Management Platform.
 *
 * Modules:
 * - App Management: SCIM provisioning, SSO, license management
 * - Device Management (MDM): Enrollment, policy enforcement, remote wipe
 * - Identity & Access: SSO, MFA, password manager
 */
@SpringBootApplication
@EnableKafka
public class ItCloudServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ItCloudServiceApplication.class, args);
    }
}
