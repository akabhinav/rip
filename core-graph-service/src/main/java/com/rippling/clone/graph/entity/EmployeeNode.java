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

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Employee Node in the Employee Graph.
 * Represents an employment record with relationships to manager, location, devices, apps, etc.
 */
@Node("Employee")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
    private String id;

    private String tenantId;
    private String userId;
    private String employeeNumber;

    // Job Information
    private String jobTitle;
    private String department;
    private String employmentType; // FULL_TIME, PART_TIME, CONTRACTOR

    // Compensation
    private BigDecimal salary;
    private String currency;
    private String compensationType; // SALARY, HOURLY

    // Dates
    private LocalDate hireDate;
    private LocalDate terminationDate;

    // Status
    private String status; // ACTIVE, TERMINATED, ON_LEAVE

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    // Relationships
    @Relationship(type = "REPORTS_TO", direction = Relationship.Direction.OUTGOING)
    private EmployeeNode manager;

    @Relationship(type = "MANAGES", direction = Relationship.Direction.INCOMING)
    private Set<EmployeeNode> directReports = new HashSet<>();

    @Relationship(type = "WORKS_AT", direction = Relationship.Direction.OUTGOING)
    private LocationNode location;

    @Relationship(type = "ASSIGNED_TO", direction = Relationship.Direction.INCOMING)
    private Set<DeviceNode> assignedDevices = new HashSet<>();

    @Relationship(type = "HAS_ACCESS_TO", direction = Relationship.Direction.OUTGOING)
    private Set<ApplicationNode> applications = new HashSet<>();

    @Relationship(type = "MEMBER_OF", direction = Relationship.Direction.OUTGOING)
    private Set<PolicyGroupNode> policyGroups = new HashSet<>();

    @Relationship(type = "HAS_ROLE", direction = Relationship.Direction.OUTGOING)
    private Set<RoleNode> roles = new HashSet<>();
}
