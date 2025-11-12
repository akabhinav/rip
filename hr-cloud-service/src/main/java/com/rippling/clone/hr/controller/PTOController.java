package com.rippling.clone.hr.controller;

import com.rippling.clone.hr.entity.PTORequest;
import com.rippling.clone.hr.service.PTOService;
import com.rippling.clone.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API for PTO (Paid Time Off) management.
 */
@RestController
@RequestMapping("/api/v1/hr/pto")
@RequiredArgsConstructor
public class PTOController {

    private final PTOService ptoService;

    @PostMapping("/requests")
    public ResponseEntity<ApiResponse<PTORequest>> createPTORequest(
            @RequestBody PTORequest ptoRequest,
            @RequestHeader("X-Tenant-Id") String tenantId) {

        PTORequest created = ptoService.createPTORequest(ptoRequest, tenantId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(created, "PTO request created successfully"));
    }

    @GetMapping("/requests/employee/{employeeId}")
    public ResponseEntity<ApiResponse<List<PTORequest>>> getEmployeePTORequests(
            @PathVariable String employeeId,
            @RequestHeader("X-Tenant-Id") String tenantId) {

        List<PTORequest> requests = ptoService.getEmployeePTORequests(employeeId, tenantId);
        return ResponseEntity.ok(ApiResponse.success(requests));
    }

    @GetMapping("/requests/pending")
    public ResponseEntity<ApiResponse<List<PTORequest>>> getPendingPTORequests(
            @RequestHeader("X-Tenant-Id") String tenantId) {

        List<PTORequest> requests = ptoService.getPendingPTORequests(tenantId);
        return ResponseEntity.ok(ApiResponse.success(requests));
    }

    @PostMapping("/requests/{requestId}/approve")
    public ResponseEntity<ApiResponse<PTORequest>> approvePTORequest(
            @PathVariable String requestId,
            @RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam String approverId) {

        PTORequest approved = ptoService.approvePTORequest(requestId, tenantId, approverId);
        return ResponseEntity.ok(ApiResponse.success(approved, "PTO request approved"));
    }

    @PostMapping("/requests/{requestId}/reject")
    public ResponseEntity<ApiResponse<PTORequest>> rejectPTORequest(
            @PathVariable String requestId,
            @RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam String approverId,
            @RequestParam String reason) {

        PTORequest rejected = ptoService.rejectPTORequest(requestId, tenantId, approverId, reason);
        return ResponseEntity.ok(ApiResponse.success(rejected, "PTO request rejected"));
    }
}
