#!/bin/bash

# Rippling Clone - Stop All Microservices

set -e

echo "=========================================="
echo "Stopping All Microservices"
echo "=========================================="

# Function to stop a service
stop_service() {
    local service_name=$1

    if [ -f "logs/${service_name}.pid" ]; then
        local pid=$(cat logs/${service_name}.pid)
        echo "Stopping $service_name (PID: $pid)..."
        kill $pid 2>/dev/null || echo "$service_name already stopped"
        rm -f logs/${service_name}.pid
    else
        echo "$service_name is not running"
    fi
}

# Stop all services
stop_service "api-gateway"
stop_service "analytics-service"
stop_service "workflow-service"
stop_service "finance-cloud-service"
stop_service "it-cloud-service"
stop_service "hr-cloud-service"
stop_service "core-graph-service"

echo ""
echo "All services stopped!"
echo ""
echo "To stop infrastructure:"
echo "  docker-compose down"
