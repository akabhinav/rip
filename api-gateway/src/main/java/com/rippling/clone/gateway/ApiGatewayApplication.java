package com.rippling.clone.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API Gateway for the Rippling Clone system.
 *
 * Routes requests to the appropriate microservices:
 * - /api/v1/graph/** -> Core Graph Service
 * - /api/v1/hr/** -> HR Cloud Service
 * - /api/v1/it/** -> IT Cloud Service
 * - /api/v1/finance/** -> Finance Cloud Service
 * - /api/v1/workflow/** -> Workflow Service
 * - /api/v1/analytics/** -> Analytics Service
 */
@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
