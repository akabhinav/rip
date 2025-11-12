package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Device - A company asset (e.g., MacBook Pro, iPhone).
 * Represents physical devices in the IT inventory.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Device {
    private String id;
    private String tenantId;
    private String assignedToEmployeeId; // Links to Employee

    // Device Information
    private DeviceType deviceType;
    private String manufacturer;
    private String model;
    private String serialNumber;
    private String assetTag;

    // OS Information
    private String osType; // macOS, Windows, iOS, Android
    private String osVersion;

    // Security
    private boolean encryptionEnabled;
    private boolean firewallEnabled;
    private Instant lastSyncedAt;

    // Status
    private DeviceStatus status;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;
    private Instant assignedAt;

    public enum DeviceType {
        LAPTOP, DESKTOP, PHONE, TABLET
    }

    public enum DeviceStatus {
        AVAILABLE, ASSIGNED, IN_REPAIR, RETIRED, LOST
    }
}
