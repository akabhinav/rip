package com.rippling.clone.shared.events;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Event published when a device is assigned to an employee.
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DeviceAssignedEvent extends BaseEvent {
    private String deviceId;
    private String employeeId;
    private String deviceType; // Laptop, Phone, Tablet
    private String serialNumber;
    private String osVersion;

    public DeviceAssignedEvent(String deviceId, String employeeId, String tenantId,
                               String deviceType, String serialNumber, String osVersion) {
        super(deviceId, "Device", tenantId);
        this.deviceId = deviceId;
        this.employeeId = employeeId;
        this.deviceType = deviceType;
        this.serialNumber = serialNumber;
        this.osVersion = osVersion;
    }
}
