package com.rippling.clone.hr.service;

import com.rippling.clone.hr.entity.PTORequest;
import com.rippling.clone.hr.repository.PTORequestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Service for managing PTO (Paid Time Off) requests.
 * Handles creation, approval, and policy enforcement.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class PTOService {

    private final PTORequestRepository ptoRequestRepository;

    @Transactional
    public PTORequest createPTORequest(PTORequest ptoRequest, String tenantId) {
        log.info("Creating PTO request for employee: {} in tenant: {}",
                ptoRequest.getEmployeeId(), tenantId);

        ptoRequest.setTenantId(tenantId);

        // Calculate days requested
        long days = ChronoUnit.DAYS.between(ptoRequest.getStartDate(), ptoRequest.getEndDate()) + 1;
        ptoRequest.setDaysRequested((int) days);

        // TODO: Check policy constraints (e.g., must be > 14 days in advance)
        // TODO: Check available PTO balance

        return ptoRequestRepository.save(ptoRequest);
    }

    @Transactional
    public PTORequest approvePTORequest(String requestId, String tenantId, String approverId) {
        log.info("Approving PTO request: {} by approver: {}", requestId, approverId);

        PTORequest request = ptoRequestRepository.findByIdAndTenantId(requestId, tenantId)
                .orElseThrow(() -> new RuntimeException("PTO request not found"));

        request.setStatus(PTORequest.PTOStatus.APPROVED);
        request.setApproverId(approverId);
        request.setApprovedAt(Instant.now());

        // TODO: Publish event for workflow tracking

        return ptoRequestRepository.save(request);
    }

    @Transactional
    public PTORequest rejectPTORequest(String requestId, String tenantId,
                                      String approverId, String reason) {
        log.info("Rejecting PTO request: {} by approver: {}", requestId, approverId);

        PTORequest request = ptoRequestRepository.findByIdAndTenantId(requestId, tenantId)
                .orElseThrow(() -> new RuntimeException("PTO request not found"));

        request.setStatus(PTORequest.PTOStatus.REJECTED);
        request.setApproverId(approverId);
        request.setRejectionReason(reason);

        return ptoRequestRepository.save(request);
    }

    public List<PTORequest> getEmployeePTORequests(String employeeId, String tenantId) {
        return ptoRequestRepository.findByEmployeeIdAndTenantId(employeeId, tenantId);
    }

    public List<PTORequest> getPendingPTORequests(String tenantId) {
        return ptoRequestRepository.findByTenantIdAndStatus(tenantId, PTORequest.PTOStatus.PENDING);
    }
}
