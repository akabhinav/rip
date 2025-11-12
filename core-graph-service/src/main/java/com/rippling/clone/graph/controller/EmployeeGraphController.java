package com.rippling.clone.graph.controller;

import com.rippling.clone.graph.entity.EmployeeNode;
import com.rippling.clone.graph.service.EmployeeGraphService;
import com.rippling.clone.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST API for Employee Graph operations.
 * Provides endpoints for managing employees and querying the graph.
 */
@RestController
@RequestMapping("/api/v1/graph/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeGraphController {

    private final EmployeeGraphService employeeGraphService;

    /**
     * Create a new employee.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeNode>> createEmployee(
            @RequestBody EmployeeNode employee,
            @RequestHeader("X-Tenant-Id") String tenantId) {

        log.info("Creating employee for tenant: {}", tenantId);
        EmployeeNode created = employeeGraphService.createEmployee(employee, tenantId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(created, "Employee created successfully"));
    }

    /**
     * Get employee by ID.
     */
    @GetMapping("/{employeeId}")
    public ResponseEntity<ApiResponse<EmployeeNode>> getEmployee(
            @PathVariable String employeeId,
            @RequestHeader("X-Tenant-Id") String tenantId) {

        EmployeeNode employee = employeeGraphService.getEmployee(employeeId, tenantId);
        return ResponseEntity.ok(ApiResponse.success(employee));
    }

    /**
     * Get all active employees.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeNode>>> getAllEmployees(
            @RequestHeader("X-Tenant-Id") String tenantId) {

        List<EmployeeNode> employees = employeeGraphService.getAllEmployees(tenantId);
        return ResponseEntity.ok(ApiResponse.success(employees));
    }

    /**
     * Terminate an employee.
     */
    @PostMapping("/{employeeId}/terminate")
    public ResponseEntity<ApiResponse<EmployeeNode>> terminateEmployee(
            @PathVariable String employeeId,
            @RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate terminationDate,
            @RequestParam String reason) {

        EmployeeNode terminated = employeeGraphService.terminateEmployee(
                employeeId, tenantId, terminationDate, reason);

        return ResponseEntity.ok(ApiResponse.success(terminated,
                "Employee terminated successfully. Deprovisioning workflows initiated."));
    }

    /**
     * Promote an employee (change manager/title/department).
     */
    @PostMapping("/{employeeId}/promote")
    public ResponseEntity<ApiResponse<EmployeeNode>> promoteEmployee(
            @PathVariable String employeeId,
            @RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam(required = false) String newManagerId,
            @RequestParam String newJobTitle,
            @RequestParam String newDepartment) {

        EmployeeNode promoted = employeeGraphService.promoteEmployee(
                employeeId, tenantId, newManagerId, newJobTitle, newDepartment);

        return ResponseEntity.ok(ApiResponse.success(promoted,
                "Employee promoted successfully"));
    }

    /**
     * Get org chart for a manager.
     */
    @GetMapping("/{managerId}/org-chart")
    public ResponseEntity<ApiResponse<List<EmployeeNode>>> getOrgChart(
            @PathVariable String managerId,
            @RequestHeader("X-Tenant-Id") String tenantId) {

        List<EmployeeNode> orgChart = employeeGraphService.getOrgChart(managerId, tenantId);
        return ResponseEntity.ok(ApiResponse.success(orgChart));
    }

    /**
     * Get direct reports for a manager.
     */
    @GetMapping("/{managerId}/direct-reports")
    public ResponseEntity<ApiResponse<List<EmployeeNode>>> getDirectReports(
            @PathVariable String managerId,
            @RequestHeader("X-Tenant-Id") String tenantId) {

        List<EmployeeNode> directReports = employeeGraphService.getDirectReports(managerId, tenantId);
        return ResponseEntity.ok(ApiResponse.success(directReports));
    }

    /**
     * Historical query: Get org chart as of a specific date.
     */
    @GetMapping("/historical")
    public ResponseEntity<ApiResponse<List<EmployeeNode>>> getHistoricalEmployees(
            @RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate asOfDate) {

        List<EmployeeNode> employees = employeeGraphService.getActiveEmployeesAsOf(tenantId, asOfDate);
        return ResponseEntity.ok(ApiResponse.success(employees));
    }
}
