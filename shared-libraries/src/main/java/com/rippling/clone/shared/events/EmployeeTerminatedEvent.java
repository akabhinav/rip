package com.rippling.clone.shared.events;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Event published when an employee is terminated.
 * This is the critical event that triggers deprovisioning workflows.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeTerminatedEvent extends BaseEvent {
    private String employeeId;
    private String userId;
    private LocalDate terminationDate;
    private String terminationReason;
    private boolean hasCorporateCard;
    private String[] assignedDeviceIds;
    private String[] assignedAppIds;

    public EmployeeTerminatedEvent(String employeeId, String userId, String tenantId,
                                   LocalDate terminationDate, String terminationReason,
                                   boolean hasCorporateCard, String[] assignedDeviceIds,
                                   String[] assignedAppIds) {
        super(employeeId, "Employee", tenantId);
        this.employeeId = employeeId;
        this.userId = userId;
        this.terminationDate = terminationDate;
        this.terminationReason = terminationReason;
        this.hasCorporateCard = hasCorporateCard;
        this.assignedDeviceIds = assignedDeviceIds;
        this.assignedAppIds = assignedAppIds;
    }
}
