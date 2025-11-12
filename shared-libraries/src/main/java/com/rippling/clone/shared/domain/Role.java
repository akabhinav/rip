package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Set;

/**
 * Role - An access control definition (e.g., "Manager", "Admin").
 * Defines permissions for users in the system.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    private String id;
    private String tenantId;

    // Role Information
    private String name;
    private String description;

    // Permissions
    private Set<String> permissions; // e.g., ["view_compensation", "approve_pto"]

    // Scope
    private RoleScope scope;

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    public enum RoleScope {
        GLOBAL, // Applies to all employees
        DEPARTMENT, // Applies to specific department
        MANAGER, // Applies to direct reports only
        SELF // Applies to self only
    }
}
