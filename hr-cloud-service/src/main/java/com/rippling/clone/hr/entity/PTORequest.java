package com.rippling.clone.hr.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;

/**
 * PTO (Paid Time Off) Request entity.
 */
@Entity
@Table(name = "pto_requests")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PTORequest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String tenantId;

    @Column(nullable = false)
    private String employeeId;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    private Integer daysRequested;

    @Enumerated(EnumType.STRING)
    private PTOType ptoType;

    private String reason;

    @Enumerated(EnumType.STRING)
    private PTOStatus status;

    private String approverId;
    private Instant approvedAt;
    private String rejectionReason;

    private Instant createdAt;
    private Instant updatedAt;

    public enum PTOType {
        VACATION, SICK, PERSONAL, BEREAVEMENT, PARENTAL
    }

    public enum PTOStatus {
        PENDING, APPROVED, REJECTED, CANCELLED
    }

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
        status = PTOStatus.PENDING;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}
