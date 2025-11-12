package com.rippling.clone.shared.events;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Base class for all domain events in the system.
 * Immutable event that represents something that happened in the past.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "eventType")
@JsonSubTypes({
    @JsonSubTypes.Type(value = EmployeeCreatedEvent.class, name = "EMPLOYEE_CREATED"),
    @JsonSubTypes.Type(value = EmployeeTerminatedEvent.class, name = "EMPLOYEE_TERMINATED"),
    @JsonSubTypes.Type(value = EmployeePromotedEvent.class, name = "EMPLOYEE_PROMOTED"),
    @JsonSubTypes.Type(value = DeviceAssignedEvent.class, name = "DEVICE_ASSIGNED"),
    @JsonSubTypes.Type(value = AppProvisionedEvent.class, name = "APP_PROVISIONED"),
    @JsonSubTypes.Type(value = EmployeeAddedToPolicyGroupEvent.class, name = "EMPLOYEE_ADDED_TO_POLICY_GROUP")
})
public abstract class BaseEvent {
    private String eventId = UUID.randomUUID().toString();
    private Instant timestamp = Instant.now();
    private String aggregateId;
    private String aggregateType;
    private String tenantId; // Multi-tenancy support
    private Integer version = 1;

    public BaseEvent(String aggregateId, String aggregateType, String tenantId) {
        this.eventId = UUID.randomUUID().toString();
        this.timestamp = Instant.now();
        this.aggregateId = aggregateId;
        this.aggregateType = aggregateType;
        this.tenantId = tenantId;
        this.version = 1;
    }
}
