package com.rippling.clone.shared.events;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Event published when an employee is added to a policy group.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeeAddedToPolicyGroupEvent extends BaseEvent {
    private String employeeId;
    private String policyGroupId;
    private String policyGroupName;

    public EmployeeAddedToPolicyGroupEvent(String employeeId, String policyGroupId,
                                           String tenantId, String policyGroupName) {
        super(employeeId, "Employee", tenantId);
        this.employeeId = employeeId;
        this.policyGroupId = policyGroupId;
        this.policyGroupName = policyGroupName;
    }
}
