package com.rippling.clone.shared.events;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Event published when a new employee is created in the system.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeCreatedEvent extends BaseEvent {
    private String employeeId;
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private String jobTitle;
    private String department;
    private String managerId;
    private String employmentType; // FT, PT, Contractor
    private String locationId;

    public EmployeeCreatedEvent(String employeeId, String userId, String tenantId,
                                String firstName, String lastName, String email,
                                String jobTitle, String department, String managerId,
                                String employmentType, String locationId) {
        super(employeeId, "Employee", tenantId);
        this.employeeId = employeeId;
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.jobTitle = jobTitle;
        this.department = department;
        this.managerId = managerId;
        this.employmentType = employmentType;
        this.locationId = locationId;
    }
}
