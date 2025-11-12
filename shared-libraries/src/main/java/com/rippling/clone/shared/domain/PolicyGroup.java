package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

/**
 * PolicyGroup - A set of rules (e.g., "US-Based Engineers").
 * Used to apply policies to groups of employees.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PolicyGroup {
    private String id;
    private String tenantId;

    // Group Information
    private String name;
    private String description;

    // Criteria (JSON representation of conditions)
    // Example: {"department": "Engineering", "location": "US"}
    private Map<String, Object> criteria;

    // Policy Configuration
    private PolicyType policyType;
    private Map<String, Object> policyConfig;

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    public enum PolicyType {
        PTO, EXPENSE, SECURITY, ACCESS_CONTROL, COMPLIANCE
    }
}
