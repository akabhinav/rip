package com.rippling.clone.hr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * HR Cloud Service - Comprehensive HRIS Platform.
 *
 * Modules:
 * - Core HRIS: Onboarding, Offboarding, Time & Attendance, PTO
 * - US Payroll: Full-service payroll processing
 * - Benefits Administration: Carrier integrations, enrollment
 * - Recruiting (ATS): Applicant tracking system
 * - Performance: Reviews, 360 feedback, OKRs
 * - Learning (LMS): Training and course management
 */
@SpringBootApplication
@EnableKafka
public class HrCloudServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(HrCloudServiceApplication.class, args);
    }
}
