package com.rippling.clone.graph.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.Instant;

/**
 * Location Node in the Employee Graph.
 * Represents a physical office or work location.
 */
@Node("Location")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LocationNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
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
    private String locationType; // HEADQUARTERS, BRANCH_OFFICE, REMOTE

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;
}
