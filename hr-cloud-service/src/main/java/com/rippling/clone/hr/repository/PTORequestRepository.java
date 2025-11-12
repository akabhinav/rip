package com.rippling.clone.hr.repository;

import com.rippling.clone.hr.entity.PTORequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PTORequestRepository extends JpaRepository<PTORequest, String> {
    List<PTORequest> findByEmployeeIdAndTenantId(String employeeId, String tenantId);
    List<PTORequest> findByTenantIdAndStatus(String tenantId, PTORequest.PTOStatus status);
    Optional<PTORequest> findByIdAndTenantId(String id, String tenantId);
}
