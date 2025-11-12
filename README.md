# Rippling Clone - Enterprise Workforce Management Platform

A production-ready, full-stack clone of the Rippling platform built with Java, Spring Boot, and microservices architecture.

## Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [Microservices](#microservices)
- [API Documentation](#api-documentation)
- [Development](#development)
- [Testing](#testing)
- [Deployment](#deployment)

## Overview

This is a comprehensive enterprise workforce management platform that includes:

- **Core Platform**: Unified Employee Graph (Neo4j), Event-Driven Architecture (Kafka)
- **HR Cloud**: HRIS, Payroll, Benefits, Recruiting, Performance Management
- **IT Cloud**: App Management, MDM, Identity & Access (SSO, MFA)
- **Finance Cloud**: Expense Management, Corporate Cards, Bill Pay
- **Workflow Engine**: No-code automation platform
- **Analytics**: BI and reporting with Elasticsearch

## Architecture

### The Unified Employee Graph

The heart of the system is a **graph database** (Neo4j) that models all business entities and relationships:

**Nodes:**
- User, Employee, Device, Application, Location, PolicyGroup, Role

**Relationships:**
- REPORTS_TO (org chart)
- ASSIGNED_TO (device assignments)
- HAS_ACCESS_TO (app licenses)
- MEMBER_OF (policy groups)
- WORKS_AT (locations)

### Event-Driven Architecture

Every change to the graph publishes an immutable event to Kafka:
- `employee.created`
- `employee.terminated`
- `employee.promoted`
- `device.assigned`
- `app.provisioned`

All microservices subscribe to these events to maintain consistency.

## Technology Stack

### Core Technologies

- **Java 17** - LTS version with modern features
- **Spring Boot 3.2.0** - Application framework
- **Spring Cloud** - Microservices infrastructure
- **Maven** - Build tool

### Databases

- **Neo4j 5.14** - Graph database for Employee Graph
- **PostgreSQL 16** - Relational database for domain data
- **Redis 7** - Caching and rate limiting
- **Elasticsearch 8.11** - Search and analytics

### Messaging & Streaming

- **Apache Kafka 3.6** - Event streaming platform
- **Zookeeper** - Kafka coordination

### Infrastructure

- **Docker & Docker Compose** - Containerization
- **Spring Cloud Gateway** - API Gateway with rate limiting

## Prerequisites

### Required Software

1. **Java 17+**
   ```bash
   # Check version
   java -version
   # Should show: openjdk version "17" or higher
   ```

2. **Maven 3.8+**
   ```bash
   mvn -version
   # Should show: Apache Maven 3.8 or higher
   ```

3. **Docker & Docker Compose**
   ```bash
   docker --version
   docker-compose --version
   ```

### System Requirements

- **RAM**: Minimum 16GB (8GB for Docker, 8GB for services)
- **CPU**: 4+ cores recommended
- **Disk**: 10GB free space

## Quick Start

### Option 1: One-Click Startup (Recommended)

```bash
# 1. Clone the repository
cd rippling-clone

# 2. Build all services
./build.sh

# 3. Start everything (infrastructure + all microservices)
./start-all.sh

# Wait 2-3 minutes for all services to start
```

### Option 2: Manual Startup

```bash
# 1. Build
./build.sh

# 2. Start infrastructure
./start-infrastructure.sh

# 3. Wait 30 seconds for infrastructure to be ready

# 4. Start microservices
./start-services.sh
```

### Option 3: Docker Compose Only

```bash
# Start just the infrastructure
docker-compose up -d
```

### Verify Installation

```bash
# Check API Gateway
curl http://localhost:8080/actuator/health

# Check Core Graph Service
curl http://localhost:8081/actuator/health

# Should return: {"status":"UP"}
```

## Project Structure

```
rippling-clone/
├── pom.xml                      # Parent POM
├── docker-compose.yml           # Infrastructure services
├── shared-libraries/            # Common models, DTOs, events
├── core-graph-service/          # Employee Graph (Neo4j)
├── api-gateway/                 # API Gateway (Port 8080)
├── hr-cloud-service/            # HR Cloud (Port 8082)
├── it-cloud-service/            # IT Cloud (Port 8083)
├── finance-cloud-service/       # Finance Cloud (Port 8084)
├── workflow-service/            # Workflow Engine (Port 8085)
├── analytics-service/           # Analytics & BI (Port 8086)
├── build.sh                     # Build all services
├── start-all.sh                 # One-click startup
├── start-infrastructure.sh      # Start Docker services
├── start-services.sh            # Start microservices
└── stop-services.sh             # Stop microservices
```

## Microservices

### 1. Core Graph Service (Port 8081)

The foundation of the platform. Manages the unified Employee Graph.

**Key Features:**
- CRUD operations on all graph entities
- Complex graph queries (org charts, relationships)
- Event publishing to Kafka
- Historical state queries

**API Examples:**
```bash
# Create an employee
curl -X POST http://localhost:8080/api/v1/graph/employees \
  -H 'Content-Type: application/json' \
  -H 'X-Tenant-Id: tenant-1' \
  -d '{
    "userId": "user-123",
    "jobTitle": "Software Engineer",
    "department": "Engineering",
    "employmentType": "FULL_TIME",
    "salary": 120000,
    "currency": "USD",
    "hireDate": "2024-01-15"
  }'

# Get org chart
curl http://localhost:8080/api/v1/graph/employees/{managerId}/org-chart \
  -H 'X-Tenant-Id: tenant-1'

# Get direct reports
curl http://localhost:8080/api/v1/graph/employees/{managerId}/direct-reports \
  -H 'X-Tenant-Id: tenant-1'

# Terminate employee (triggers deprovisioning)
curl -X POST http://localhost:8080/api/v1/graph/employees/{employeeId}/terminate \
  -H 'X-Tenant-Id: tenant-1' \
  -d 'terminationDate=2024-12-31&reason=Resignation'
```

### 2. HR Cloud Service (Port 8082)

Comprehensive HRIS platform with payroll, benefits, and talent management.

**Modules:**
- **Core HRIS**: Onboarding, Offboarding, Time & Attendance
- **PTO Management**: Request, approval, accrual tracking
- **US Payroll**: Full-service payroll processing
- **Benefits**: Carrier integrations, enrollment
- **Recruiting (ATS)**: Applicant tracking
- **Performance**: Reviews, OKRs, 360 feedback
- **Learning (LMS)**: Training courses

**PTO API Examples:**
```bash
# Create PTO request
curl -X POST http://localhost:8080/api/v1/hr/pto/requests \
  -H 'Content-Type: application/json' \
  -H 'X-Tenant-Id: tenant-1' \
  -d '{
    "employeeId": "emp-123",
    "startDate": "2024-07-01",
    "endDate": "2024-07-05",
    "ptoType": "VACATION",
    "reason": "Summer vacation"
  }'

# Get pending PTO requests
curl http://localhost:8080/api/v1/hr/pto/requests/pending \
  -H 'X-Tenant-Id: tenant-1'

# Approve PTO request
curl -X POST http://localhost:8080/api/v1/hr/pto/requests/{requestId}/approve \
  -H 'X-Tenant-Id: tenant-1' \
  -d 'approverId=mgr-456'
```

### 3. IT Cloud Service (Port 8083)

IT management platform for app provisioning, device management, and identity.

**Modules:**
- **App Management**: SCIM/SAML provisioning, license tracking
- **Device Management (MDM)**: Enrollment, security policies, remote wipe
- **Identity & Access**: SSO, MFA, password manager

**Capabilities:**
- Automatic app provisioning on employee creation
- Automatic deprovisioning on termination
- Zero-touch device enrollment
- Dynamic access control based on graph relationships

### 4. Finance Cloud Service (Port 8084)

Finance operations platform for expenses, cards, and bill payments.

**Modules:**
- **Expense Management**: Receipt capture (OCR), policy enforcement
- **Corporate Cards**: Real-time controls, reconciliation
- **Bill Pay (AP)**: Invoice processing, PO matching, payments

**Features:**
- Policy-based approval workflows
- GL code automation
- Multi-currency support
- Integration with accounting systems (NetSuite, QuickBooks)

### 5. Workflow Service (Port 8085)

No-code automation engine that subscribes to all graph events.

**Triggers:**
- Event-based: `employee.terminated` → Lock corporate card + Wipe device
- Schedule-based: Cron jobs
- Webhook-based: External system integrations

**Logic:**
- If/Then/Else conditions
- Loops and iterations
- Approval workflows
- External API calls

**Example Workflow:**
```
WHEN employee.terminated
  IF employee.hasCorporateCard == true
    THEN call FinanceCloud.lockCard(cardId)
  AND call ITCloud.wipeDevice(deviceId)
  AND send Slack message to manager
```

### 6. Analytics Service (Port 8086)

BI and reporting platform powered by Elasticsearch.

**Features:**
- Real-time event indexing from Kafka
- Pre-built reports (headcount, turnover, costs)
- Custom report builder
- Dashboards

**Report Types:**
- HR: Headcount by dept/location, turnover rate, compensation bands
- IT: License costs, device inventory, security compliance
- Finance: Spend analysis, policy violations

### 7. API Gateway (Port 8080)

Central entry point for all API requests.

**Features:**
- Request routing to microservices
- Rate limiting (Redis-backed)
- CORS configuration
- Load balancing

## API Documentation

### Base URLs

All APIs are accessed through the API Gateway:

```
http://localhost:8080/api/v1/graph/**     → Core Graph Service
http://localhost:8080/api/v1/hr/**        → HR Cloud Service
http://localhost:8080/api/v1/it/**        → IT Cloud Service
http://localhost:8080/api/v1/finance/**   → Finance Cloud Service
http://localhost:8080/api/v1/workflow/**  → Workflow Service
http://localhost:8080/api/v1/analytics/** → Analytics Service
```

### Authentication

All requests require the `X-Tenant-Id` header for multi-tenancy:

```bash
curl http://localhost:8080/api/v1/graph/employees \
  -H 'X-Tenant-Id: tenant-1'
```

### Standard Response Format

All APIs return a standard response:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "timestamp": "2024-01-15T10:30:00Z"
}
```

## Development

### Building Services

```bash
# Build all services
mvn clean install

# Build specific service
cd core-graph-service
mvn clean install

# Skip tests
mvn clean install -DskipTests
```

### Running Services Locally

```bash
# Run specific service
cd core-graph-service
mvn spring-boot:run

# Or use Java directly
java -jar target/core-graph-service-1.0.0-SNAPSHOT.jar
```

### Viewing Logs

```bash
# Service logs (if started with start-services.sh)
tail -f logs/core-graph-service.log
tail -f logs/hr-cloud-service.log

# Docker logs
docker-compose logs -f kafka
docker-compose logs -f neo4j
```

### Accessing Infrastructure UIs

- **Neo4j Browser**: http://localhost:7474 (neo4j/password123)
- **Kafka UI**: http://localhost:8080
- **Kibana**: http://localhost:5601
- **Elasticsearch**: http://localhost:9200

### Hot Reload

For development with hot reload, use Spring Boot DevTools:

```bash
cd core-graph-service
mvn spring-boot:run -Dspring-boot.run.fork=false
```

## Testing

### Run All Tests

```bash
mvn test
```

### Run Tests for Specific Service

```bash
cd core-graph-service
mvn test
```

### Integration Tests

```bash
mvn verify
```

## Deployment

### Docker Deployment

Build Docker images for each service:

```bash
# Build Docker image
cd core-graph-service
docker build -t rippling-clone/core-graph-service:latest .
```

### Production Considerations

1. **Multi-Tenancy**: Strict tenant isolation in database queries
2. **Security**:
   - Enable HTTPS/TLS
   - Add authentication (OAuth2, JWT)
   - Encrypt sensitive data (PII, financial)
3. **Scalability**:
   - Horizontal scaling with Kubernetes
   - Database replication
   - Kafka partitioning
4. **Monitoring**:
   - Prometheus + Grafana
   - ELK Stack for logs
   - Distributed tracing (Zipkin)

## Management Scripts

### Start Everything

```bash
./start-all.sh
```

### Stop Services

```bash
./stop-services.sh
```

### Stop Infrastructure

```bash
docker-compose down
```

### Clean Up

```bash
# Stop all services
./stop-services.sh

# Remove Docker volumes (WARNING: deletes all data)
docker-compose down -v

# Clean Maven build artifacts
mvn clean
```

## Troubleshooting

### Services Not Starting

```bash
# Check if ports are already in use
lsof -i :8080  # API Gateway
lsof -i :8081  # Core Graph

# Check Docker services
docker-compose ps
```

### Neo4j Connection Issues

```bash
# Check Neo4j logs
docker-compose logs neo4j

# Verify connection
docker exec -it rippling-neo4j cypher-shell -u neo4j -p password123
```

### Kafka Issues

```bash
# Check Kafka logs
docker-compose logs kafka

# List topics
docker exec -it rippling-kafka kafka-topics --list --bootstrap-server localhost:9092
```

### Database Issues

```bash
# Connect to PostgreSQL
docker exec -it rippling-postgres psql -U rippling -d hr_db

# List databases
\l

# List tables
\dt
```

## Next Steps

1. **Add Authentication**: Implement OAuth2/JWT
2. **Extend HR Cloud**: Add payroll engine, benefits enrollment
3. **Build Frontend**: React/Vue.js dashboard
4. **Add Monitoring**: Prometheus, Grafana, ELK
5. **Production Deployment**: Kubernetes, Helm charts
6. **Add More Integrations**: Google Workspace, Slack, etc.

## Contributing

1. Fork the repository
2. Create feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open pull request

## License

This project is for educational purposes.

## Contact

For questions or support, please open an issue on GitHub.

---

Built with ❤️ using Java, Spring Boot, and modern microservices architecture.
