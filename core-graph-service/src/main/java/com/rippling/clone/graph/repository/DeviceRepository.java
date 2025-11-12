package com.rippling.clone.graph.repository;

import com.rippling.clone.graph.entity.DeviceNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends Neo4jRepository<DeviceNode, String> {
    Optional<DeviceNode> findByIdAndTenantId(String id, String tenantId);
    Optional<DeviceNode> findBySerialNumberAndTenantId(String serialNumber, String tenantId);
    List<DeviceNode> findByTenantIdAndStatus(String tenantId, String status);
}
