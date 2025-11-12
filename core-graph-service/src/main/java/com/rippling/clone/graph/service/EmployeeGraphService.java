package com.rippling.clone.graph.service;

import com.rippling.clone.graph.entity.EmployeeNode;
import com.rippling.clone.graph.entity.UserNode;
import com.rippling.clone.graph.repository.EmployeeRepository;
import com.rippling.clone.graph.repository.UserRepository;
import com.rippling.clone.shared.constants.EventTopics;
import com.rippling.clone.shared.events.EmployeeCreatedEvent;
import com.rippling.clone.shared.events.EmployeePromotedEvent;
import com.rippling.clone.shared.events.EmployeeTerminatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

/**
 * Service for managing the Employee Graph.
 * Handles CRUD operations and publishes events to Kafka.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeGraphService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Create a new employee and publish EmployeeCreatedEvent.
     */
    @Transactional
    public EmployeeNode createEmployee(EmployeeNode employee, String tenantId) {
        log.info("Creating employee for tenant: {}", tenantId);

        employee.setTenantId(tenantId);
        employee.setCreatedAt(Instant.now());
        employee.setUpdatedAt(Instant.now());
        employee.setStatus("ACTIVE");

        EmployeeNode savedEmployee = employeeRepository.save(employee);

        // Publish event to Kafka
        EmployeeCreatedEvent event = new EmployeeCreatedEvent(
                savedEmployee.getId(),
                savedEmployee.getUserId(),
                tenantId,
                null, // firstName from User
                null, // lastName from User
                null, // email from User
                savedEmployee.getJobTitle(),
                savedEmployee.getDepartment(),
                savedEmployee.getManager() != null ? savedEmployee.getManager().getId() : null,
                savedEmployee.getEmploymentType(),
                savedEmployee.getLocation() != null ? savedEmployee.getLocation().getId() : null
        );

        kafkaTemplate.send(EventTopics.EMPLOYEE_EVENTS, savedEmployee.getId(), event);
        log.info("Published EmployeeCreatedEvent for employee: {}", savedEmployee.getId());

        return savedEmployee;
    }

    /**
     * Terminate an employee and publish EmployeeTerminatedEvent.
     * This triggers deprovisioning workflows across all systems.
     */
    @Transactional
    public EmployeeNode terminateEmployee(String employeeId, String tenantId,
                                         LocalDate terminationDate, String reason) {
        log.info("Terminating employee: {} for tenant: {}", employeeId, tenantId);

        EmployeeNode employee = employeeRepository.findByIdAndTenantId(employeeId, tenantId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setStatus("TERMINATED");
        employee.setTerminationDate(terminationDate);
        employee.setUpdatedAt(Instant.now());

        EmployeeNode savedEmployee = employeeRepository.save(employee);

        // Collect data for deprovisioning
        List<Object> devices = employeeRepository.findAssignedDevices(employeeId, tenantId);
        List<Object> apps = employeeRepository.findAccessibleApplications(employeeId, tenantId);

        // Publish termination event
        EmployeeTerminatedEvent event = new EmployeeTerminatedEvent(
                savedEmployee.getId(),
                savedEmployee.getUserId(),
                tenantId,
                terminationDate,
                reason,
                false, // TODO: Check if has corporate card
                new String[]{}, // TODO: Convert devices to IDs
                new String[]{}  // TODO: Convert apps to IDs
        );

        kafkaTemplate.send(EventTopics.EMPLOYEE_EVENTS, savedEmployee.getId(), event);
        log.info("Published EmployeeTerminatedEvent for employee: {}", savedEmployee.getId());

        return savedEmployee;
    }

    /**
     * Promote employee (change manager/title/department).
     * Updates the REPORTS_TO relationship in the graph.
     */
    @Transactional
    public EmployeeNode promoteEmployee(String employeeId, String tenantId,
                                       String newManagerId, String newJobTitle,
                                       String newDepartment) {
        log.info("Promoting employee: {} for tenant: {}", employeeId, tenantId);

        EmployeeNode employee = employeeRepository.findByIdAndTenantId(employeeId, tenantId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        String oldManagerId = employee.getManager() != null ? employee.getManager().getId() : null;
        String oldJobTitle = employee.getJobTitle();
        String oldDepartment = employee.getDepartment();

        // Update employee
        if (newManagerId != null) {
            EmployeeNode newManager = employeeRepository.findByIdAndTenantId(newManagerId, tenantId)
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
            employee.setManager(newManager);
        }

        employee.setJobTitle(newJobTitle);
        employee.setDepartment(newDepartment);
        employee.setUpdatedAt(Instant.now());

        EmployeeNode savedEmployee = employeeRepository.save(employee);

        // Publish promotion event
        EmployeePromotedEvent event = new EmployeePromotedEvent(
                savedEmployee.getId(),
                tenantId,
                oldManagerId,
                newManagerId,
                oldJobTitle,
                newJobTitle,
                oldDepartment,
                newDepartment
        );

        kafkaTemplate.send(EventTopics.EMPLOYEE_EVENTS, savedEmployee.getId(), event);
        log.info("Published EmployeePromotedEvent for employee: {}", savedEmployee.getId());

        return savedEmployee;
    }

    /**
     * Get employee by ID.
     */
    public EmployeeNode getEmployee(String employeeId, String tenantId) {
        return employeeRepository.findByIdAndTenantId(employeeId, tenantId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    /**
     * Get all employees for a tenant.
     */
    public List<EmployeeNode> getAllEmployees(String tenantId) {
        return employeeRepository.findByTenantIdAndStatus(tenantId, "ACTIVE");
    }

    /**
     * Get org chart for a manager.
     */
    public List<EmployeeNode> getOrgChart(String managerId, String tenantId) {
        return employeeRepository.findOrgChart(managerId, tenantId);
    }

    /**
     * Get direct reports for a manager.
     */
    public List<EmployeeNode> getDirectReports(String managerId, String tenantId) {
        return employeeRepository.findDirectReports(managerId, tenantId);
    }

    /**
     * Historical query: Get org chart as of a specific date.
     */
    public List<EmployeeNode> getActiveEmployeesAsOf(String tenantId, LocalDate asOfDate) {
        return employeeRepository.findActiveEmployeesAsOf(tenantId, asOfDate);
    }
}
