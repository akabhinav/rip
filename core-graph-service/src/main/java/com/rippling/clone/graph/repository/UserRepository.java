package com.rippling.clone.graph.repository;

import com.rippling.clone.graph.entity.UserNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends Neo4jRepository<UserNode, String> {
    Optional<UserNode> findByEmailAndTenantId(String email, String tenantId);
    Optional<UserNode> findByIdAndTenantId(String id, String tenantId);
}
