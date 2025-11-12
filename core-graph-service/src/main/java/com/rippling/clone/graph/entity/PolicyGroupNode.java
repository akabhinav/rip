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
import java.util.Map;

/**
 * PolicyGroup Node in the Employee Graph.
 * Represents a group of policies applied to employees.
 */
@Node("PolicyGroup")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PolicyGroupNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
    private String id;

    private String tenantId;

    // Group Information
    private String name;
    private String description;

    // Criteria (stored as JSON string in Neo4j)
    private String criteriaJson;

    // Policy Configuration
    private String policyType; // PTO, EXPENSE, SECURITY
    private String policyConfigJson;

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;
}
