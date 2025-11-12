package com.rippling.clone.graph;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.neo4j.repository.config.EnableNeo4jRepositories;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Core Graph Service - The heart of the Rippling Clone system.
 *
 * This service manages the unified Employee Graph using Neo4j,
 * which serves as the single source of truth for all entities
 * and their relationships in the business.
 */
@SpringBootApplication
@EnableNeo4jRepositories
@EnableKafka
public class CoreGraphServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreGraphServiceApplication.class, args);
    }
}
