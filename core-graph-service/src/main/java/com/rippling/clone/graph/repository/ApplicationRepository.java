package com.rippling.clone.graph.repository;

import com.rippling.clone.graph.entity.ApplicationNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends Neo4jRepository<ApplicationNode, String> {
    Optional<ApplicationNode> findByIdAndTenantId(String id, String tenantId);
    List<ApplicationNode> findByTenantIdAndActive(String tenantId, boolean active);
    Optional<ApplicationNode> findByNameAndTenantId(String name, String tenantId);
}
