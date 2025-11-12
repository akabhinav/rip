package com.rippling.clone.graph.repository;

import com.rippling.clone.graph.entity.EmployeeNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Employee Graph operations.
 * Provides both standard CRUD and custom graph queries.
 */
@Repository
public interface EmployeeRepository extends Neo4jRepository<EmployeeNode, String> {

    Optional<EmployeeNode> findByIdAndTenantId(String id, String tenantId);

    Optional<EmployeeNode> findByEmployeeNumberAndTenantId(String employeeNumber, String tenantId);

    List<EmployeeNode> findByTenantIdAndStatus(String tenantId, String status);

    List<EmployeeNode> findByTenantIdAndDepartment(String tenantId, String department);

    /**
     * Get all direct reports for a manager.
     */
    @Query("MATCH (manager:Employee {id: $managerId})<-[:REPORTS_TO]-(employee:Employee) " +
           "WHERE manager.tenantId = $tenantId " +
           "RETURN employee")
    List<EmployeeNode> findDirectReports(@Param("managerId") String managerId,
                                         @Param("tenantId") String tenantId);

    /**
     * Get entire org chart starting from a specific employee (recursive).
     */
    @Query("MATCH path = (root:Employee {id: $employeeId})<-[:REPORTS_TO*0..]-(subordinate:Employee) " +
           "WHERE root.tenantId = $tenantId " +
           "RETURN subordinate " +
           "ORDER BY length(path)")
    List<EmployeeNode> findOrgChart(@Param("employeeId") String employeeId,
                                    @Param("tenantId") String tenantId);

    /**
     * Get all devices assigned to an employee.
     */
    @Query("MATCH (employee:Employee {id: $employeeId})<-[:ASSIGNED_TO]-(device:Device) " +
           "WHERE employee.tenantId = $tenantId " +
           "RETURN device")
    List<Object> findAssignedDevices(@Param("employeeId") String employeeId,
                                     @Param("tenantId") String tenantId);

    /**
     * Get all applications an employee has access to.
     */
    @Query("MATCH (employee:Employee {id: $employeeId})-[:HAS_ACCESS_TO]->(app:Application) " +
           "WHERE employee.tenantId = $tenantId " +
           "RETURN app")
    List<Object> findAccessibleApplications(@Param("employeeId") String employeeId,
                                            @Param("tenantId") String tenantId);

    /**
     * Historical query: Get org chart as it was on a specific date.
     * (Requires temporal data - simplified version)
     */
    @Query("MATCH (employee:Employee) " +
           "WHERE employee.tenantId = $tenantId " +
           "AND employee.hireDate <= $asOfDate " +
           "AND (employee.terminationDate IS NULL OR employee.terminationDate > $asOfDate) " +
           "RETURN employee")
    List<EmployeeNode> findActiveEmployeesAsOf(@Param("tenantId") String tenantId,
                                               @Param("asOfDate") LocalDate asOfDate);

    /**
     * Find employees by policy group.
     */
    @Query("MATCH (employee:Employee)-[:MEMBER_OF]->(pg:PolicyGroup {id: $policyGroupId}) " +
           "WHERE employee.tenantId = $tenantId " +
           "RETURN employee")
    List<EmployeeNode> findByPolicyGroup(@Param("policyGroupId") String policyGroupId,
                                         @Param("tenantId") String tenantId);
}
