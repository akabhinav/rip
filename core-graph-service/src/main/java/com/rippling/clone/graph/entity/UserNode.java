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
 * User Node in the Employee Graph.
 * Represents a person in the system.
 */
@Node("User")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
    private String id;

    private String tenantId;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String photoUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private boolean active;

    @Relationship(type = "HAS_EMPLOYEE_RECORD", direction = Relationship.Direction.OUTGOING)
    private EmployeeNode employeeRecord;
}
