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
import java.util.Set;

/**
 * Role Node in the Employee Graph.
 * Represents an access control role with permissions.
 */
@Node("Role")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
    private String id;

    private String tenantId;

    // Role Information
    private String name;
    private String description;

    // Permissions (stored as comma-separated string in Neo4j)
    private String permissionsJson;

    // Scope
    private String scope; // GLOBAL, DEPARTMENT, MANAGER, SELF

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;
}
