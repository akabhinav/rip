package com.rippling.clone.graph.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.Instant;

/**
 * Device Node in the Employee Graph.
 * Represents a company-owned device (laptop, phone, etc.).
 */
@Node("Device")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
    private String id;

    private String tenantId;

    // Device Information
    private String deviceType; // LAPTOP, DESKTOP, PHONE, TABLET
    private String manufacturer;
    private String model;
    private String serialNumber;
    private String assetTag;

    // OS Information
    private String osType;
    private String osVersion;

    // Security
    private boolean encryptionEnabled;
    private boolean firewallEnabled;
    private Instant lastSyncedAt;

    // Status
    private String status; // AVAILABLE, ASSIGNED, IN_REPAIR, RETIRED

    // Audit
    private Instant createdAt;
    private Instant updatedAt;
    private Instant assignedAt;

    @Relationship(type = "ASSIGNED_TO", direction = Relationship.Direction.OUTGOING)
    private EmployeeNode assignedToEmployee;
}
