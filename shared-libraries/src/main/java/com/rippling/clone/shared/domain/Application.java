package com.rippling.clone.shared.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Application - A software service (e.g., Google Workspace, Salesforce).
 * Represents third-party or internal applications.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Application {
    private String id;
    private String tenantId;

    // App Information
    private String name;
    private String description;
    private String category; // Productivity, CRM, Development, etc.
    private String iconUrl;
    private String vendorName;

    // Integration
    private IntegrationType integrationType;
    private String samlMetadataUrl;
    private String scimEndpoint;
    private String apiEndpoint;

    // Licensing
    private LicenseModel licenseModel;
    private BigDecimal costPerLicense;
    private String currency;
    private Integer totalLicenses;
    private Integer usedLicenses;

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    public enum IntegrationType {
        SAML, OIDC, SCIM, API, MANUAL
    }

    public enum LicenseModel {
        PER_USER, FLAT_RATE, TIERED
    }
}
