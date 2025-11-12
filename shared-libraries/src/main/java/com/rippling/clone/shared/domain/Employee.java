package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

/**
 * Employee - The employment record (linked to a User).
 * Contains job information, compensation, and work details.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private String id;
    private String tenantId;
    private String userId; // Links to User
    private String employeeNumber;

    // Job Information
    private String jobTitle;
    private String department;
    private String managerId; // Links to another Employee
    private EmploymentType employmentType;

    // Compensation
    private BigDecimal salary;
    private String currency;
    private CompensationType compensationType; // SALARY, HOURLY

    // Location
    private String locationId; // Links to Location
    private String workLocationAddress;

    // Dates
    private LocalDate hireDate;
    private LocalDate terminationDate;

    // Status
    private EmployeeStatus status;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    public enum EmploymentType {
        FULL_TIME, PART_TIME, CONTRACTOR, INTERN
    }

    public enum CompensationType {
        SALARY, HOURLY
    }

    public enum EmployeeStatus {
        ACTIVE, TERMINATED, ON_LEAVE, SUSPENDED
    }
}
