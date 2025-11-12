#!/bin/bash

# Rippling Clone - Start Infrastructure
# Starts all infrastructure services (Neo4j, Kafka, PostgreSQL, Redis, Elasticsearch)

set -e

echo "=========================================="
echo "Starting Infrastructure Services"
echo "=========================================="

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo "Error: Docker is not running. Please start Docker first."
    exit 1
fi

# Start infrastructure services
docker-compose up -d neo4j zookeeper kafka postgres redis elasticsearch

echo ""
echo "Waiting for services to be ready..."
sleep 10

echo ""
echo "=========================================="
echo "Infrastructure Status"
echo "=========================================="
docker-compose ps

echo ""
echo "Infrastructure URLs:"
echo "  Neo4j Browser:     http://localhost:7474 (neo4j/password123)"
echo "  Kafka UI:          http://localhost:8080"
echo "  Kibana:            http://localhost:5601"
echo "  PostgreSQL:        localhost:5432 (rippling/rippling123)"
echo "  Redis:             localhost:6379 (password: redis123)"
echo "  Elasticsearch:     http://localhost:9200"
echo ""
echo "Infrastructure is ready!"
echo "Run './start-services.sh' to start the microservices."
