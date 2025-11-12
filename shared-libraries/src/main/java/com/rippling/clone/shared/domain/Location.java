package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Location - A physical office or legal entity.
 * Represents company locations and work sites.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    private String id;
    private String tenantId;

    // Location Information
    private String name;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private String timezone;

    // Legal Entity
    private String legalEntityName;
    private String taxId;

    // Type
    private LocationType locationType;

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    public enum LocationType {
        HEADQUARTERS, BRANCH_OFFICE, REMOTE, COWORKING
    }
}
