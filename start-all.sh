#!/bin/bash

# Rippling Clone - Start Everything
# One-click script to start infrastructure and all services

set -e

echo "=========================================="
echo "Rippling Clone - Starting Everything"
echo "=========================================="

# Start infrastructure
echo "Step 1: Starting infrastructure..."
./start-infrastructure.sh

# Wait for infrastructure to be fully ready
echo ""
echo "Waiting for infrastructure to be fully ready (30 seconds)..."
sleep 30

# Start all microservices
echo ""
echo "Step 2: Starting microservices..."
./start-services.sh

echo ""
echo "=========================================="
echo "System Ready!"
echo "=========================================="
echo ""
echo "Access the API Gateway at: http://localhost:8080"
echo ""
echo "Example API Calls:"
echo "  # Create an employee"
echo "  curl -X POST http://localhost:8080/api/v1/graph/employees \\"
echo "    -H 'Content-Type: application/json' \\"
echo "    -H 'X-Tenant-Id: tenant-1' \\"
echo "    -d '{...}'"
echo ""
echo "  # Get all employees"
echo "  curl http://localhost:8080/api/v1/graph/employees \\"
echo "    -H 'X-Tenant-Id: tenant-1'"
