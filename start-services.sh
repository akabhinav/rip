#!/bin/bash

# Rippling Clone - Start All Microservices
# Starts all Spring Boot microservices in the background

set -e

echo "=========================================="
echo "Starting All Microservices"
echo "=========================================="

# Function to start a service
start_service() {
    local service_name=$1
    local service_port=$2

    echo ""
    echo "Starting $service_name on port $service_port..."
    cd $service_name
    nohup mvn spring-boot:run > ../logs/${service_name}.log 2>&1 &
    echo $! > ../logs/${service_name}.pid
    cd ..
    echo "$service_name started (PID: $(cat logs/${service_name}.pid))"
}

# Create logs directory
mkdir -p logs

# Start services in order
start_service "core-graph-service" "8081"
sleep 5

start_service "hr-cloud-service" "8082"
sleep 3

start_service "it-cloud-service" "8083"
sleep 3

start_service "finance-cloud-service" "8084"
sleep 3

start_service "workflow-service" "8085"
sleep 3

start_service "analytics-service" "8086"
sleep 3

start_service "api-gateway" "8080"

echo ""
echo "=========================================="
echo "All Services Started!"
echo "=========================================="
echo ""
echo "Service URLs:"
echo "  API Gateway:       http://localhost:8080"
echo "  Core Graph:        http://localhost:8081"
echo "  HR Cloud:          http://localhost:8082"
echo "  IT Cloud:          http://localhost:8083"
echo "  Finance Cloud:     http://localhost:8084"
echo "  Workflow:          http://localhost:8085"
echo "  Analytics:         http://localhost:8086"
echo ""
echo "Logs are in ./logs/ directory"
echo "To stop services, run: ./stop-services.sh"
echo ""
echo "Health checks:"
echo "  curl http://localhost:8080/actuator/health"
echo "  curl http://localhost:8081/actuator/health"
