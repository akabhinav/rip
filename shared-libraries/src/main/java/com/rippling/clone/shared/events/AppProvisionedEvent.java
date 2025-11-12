package com.rippling.clone.shared.events;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Event published when an application is provisioned for an employee.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AppProvisionedEvent extends BaseEvent {
    private String appId;
    private String employeeId;
    private String appName;
    private String licenseType;
    private Double monthlyCost;

    public AppProvisionedEvent(String appId, String employeeId, String tenantId,
                               String appName, String licenseType, Double monthlyCost) {
        super(appId, "Application", tenantId);
        this.appId = appId;
        this.employeeId = employeeId;
        this.appName = appName;
        this.licenseType = licenseType;
        this.monthlyCost = monthlyCost;
    }
}
