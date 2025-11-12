package com.rippling.clone.graph.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Application Node in the Employee Graph.
 * Represents a software application (SaaS or internal).
 */
@Node("Application")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationNode {
    @Id
    @GeneratedValue(generatorClass = UUIDStringGenerator.class)
    private String id;

    private String tenantId;

    // App Information
    private String name;
    private String description;
    private String category;
    private String iconUrl;
    private String vendorName;

    // Integration
    private String integrationType; // SAML, OIDC, SCIM, API
    private String samlMetadataUrl;
    private String scimEndpoint;
    private String apiEndpoint;

    // Licensing
    private String licenseModel; // PER_USER, FLAT_RATE, TIERED
    private BigDecimal costPerLicense;
    private String currency;
    private Integer totalLicenses;
    private Integer usedLicenses;

    // Status
    private boolean active;

    // Audit
    private Instant createdAt;
    private Instant updatedAt;
}
