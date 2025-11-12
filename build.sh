#!/bin/bash

# Rippling Clone - Build Script
# Builds all microservices using Maven

set -e

echo "======================================"
echo "Rippling Clone - Building All Services"
echo "======================================"

# Check Java version
echo "Checking Java version..."
java -version

# Check Maven version
echo "Checking Maven version..."
mvn -version

# Clean and build all modules
echo ""
echo "Building all modules..."
mvn clean install -DskipTests

echo ""
echo "======================================"
echo "Build completed successfully!"
echo "======================================"
echo ""
echo "Next steps:"
echo "1. Start infrastructure: ./start-infrastructure.sh"
echo "2. Start all services: ./start-services.sh"
echo "3. Or use Docker: docker-compose up -d"
