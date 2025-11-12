package com.rippling.clone.shared.events;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Event published when an employee is promoted or has a manager change.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EmployeePromotedEvent extends BaseEvent {
    private String employeeId;
    private String oldManagerId;
    private String newManagerId;
    private String oldJobTitle;
    private String newJobTitle;
    private String oldDepartment;
    private String newDepartment;

    public EmployeePromotedEvent(String employeeId, String tenantId,
                                 String oldManagerId, String newManagerId,
                                 String oldJobTitle, String newJobTitle,
                                 String oldDepartment, String newDepartment) {
        super(employeeId, "Employee", tenantId);
        this.employeeId = employeeId;
        this.oldManagerId = oldManagerId;
        this.newManagerId = newManagerId;
        this.oldJobTitle = oldJobTitle;
        this.newJobTitle = newJobTitle;
        this.oldDepartment = oldDepartment;
        this.newDepartment = newDepartment;
    }
}
