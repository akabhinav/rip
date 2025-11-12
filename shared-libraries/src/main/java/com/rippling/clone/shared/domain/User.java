package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * User - The core person object in the Employee Graph.
 * Represents a human identity in the system.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String id;
    private String tenantId; // Multi-tenancy
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String photoUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private boolean active;
}
