package com.rippling.clone.shared.constants;

/**
 * Kafka topic constants for event streaming.
 */
public final class EventTopics {
    private EventTopics() {}

    // Employee Events
    public static final String EMPLOYEE_EVENTS = "employee-events";
    public static final String EMPLOYEE_CREATED = "employee.created";
    public static final String EMPLOYEE_TERMINATED = "employee.terminated";
    public static final String EMPLOYEE_PROMOTED = "employee.promoted";

    // Device Events
    public static final String DEVICE_EVENTS = "device-events";
    public static final String DEVICE_ASSIGNED = "device.assigned";
    public static final String DEVICE_UNASSIGNED = "device.unassigned";

    // Application Events
    public static final String APP_EVENTS = "app-events";
    public static final String APP_PROVISIONED = "app.provisioned";
    public static final String APP_DEPROVISIONED = "app.deprovisioned";

    // Policy Events
    public static final String POLICY_EVENTS = "policy-events";

    // Workflow Events
    public static final String WORKFLOW_EVENTS = "workflow-events";

    // HR Events
    public static final String HR_EVENTS = "hr-events";
    public static final String PAYROLL_EVENTS = "payroll-events";

    // Finance Events
    public static final String FINANCE_EVENTS = "finance-events";
    public static final String EXPENSE_EVENTS = "expense-events";
}
