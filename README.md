# Global Books SOA & Microservices Project

A comprehensive SOA (Service-Oriented Architecture) implementation for Global Books Inc., demonstrating enterprise-grade service decomposition, orchestration, and integration patterns.

## 🏗️ Architecture Overview

This project implements a complete e-commerce order processing system using SOA principles:

- **Catalog Service** (SOAP): Book inventory management
- **Orders Service** (REST): Order processing and management
- **Payments Service** (Node.js): Payment processing via RabbitMQ
- **Shipping Service** (Node.js): Shipping arrangement via RabbitMQ
- **BPEL Orchestrator**: Business process orchestration for "PlaceOrder" workflow
- **RabbitMQ**: Asynchronous messaging between services

## 📁 Project Structure

```
Global_Books_API/
├── design/                    # SOA design artifacts
│   ├── CatalogService.wsdl   # SOAP service definition
│   ├── soa_design.md         # SOA principles documentation
│   ├── governance_policy.md  # Service governance policies
│   └── uddi_metadata.xml     # Service registry metadata
├── services/                 # Microservices implementation
│   ├── catalog-soap/         # Java SOAP service
│   ├── orders-rest/          # Spring Boot REST service
│   ├── payments/             # Node.js payment service
│   └── shipping/             # Node.js shipping service
├── integration/              # Integration layer
│   └── rabbitmq/             # RabbitMQ configurations
├── orchestration/            # BPEL processes
│   └── bpel/                 # PlaceOrder orchestration
├── tests/                    # Test suites and data
├── config/                   # Security and build configurations
└── report/                   # Documentation and reports
```

## 🚀 Quick Start

### Prerequisites

- Docker and Docker Compose
- Java 11 (for local development)
- Node.js 14+ (for local development)
- Maven 3.6+ (for Java services)

### Using Docker Compose (Recommended)

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Global_Books_API
   ```

2. **Start all services**
   ```bash
   docker-compose up -d
   ```

3. **Check service health**
   ```bash
   # RabbitMQ Management UI
   open http://localhost:15672 (guest/guest)

   # Service endpoints
   curl http://localhost:8080/CatalogService?wsdl  # Catalog SOAP
   curl http://localhost:8081/api/orders          # Orders REST
   curl http://localhost:3002/health              # Payments
   curl http://localhost:3003/health              # Shipping
   ```

### Local Development Setup

1. **Start RabbitMQ**
   ```bash
   docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
   ```

2. **Start Java Services**
   ```bash
   # Catalog Service
   cd services/catalog-soap
   mvn clean package
   mvn tomcat7:run

   # Orders Service
   cd services/orders-rest
   mvn spring-boot:run
   ```

3. **Start Node.js Services**
   ```bash
   # Payments Service
   cd services/payments
   npm install
   npm start

   # Shipping Service
   cd services/shipping
   npm install
   npm start
   ```

## 🧪 Testing

### SOAP UI Testing (Catalog Service)

1. Import `design/CatalogService.wsdl` into SOAP UI
2. Create test cases for:
   - `getBookById` with valid/invalid IDs
   - `getAllBooks` for complete catalog
3. Configure assertions for response validation

### REST API Testing (Orders Service)

```bash
# Create an order
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 123,
    "bookId": 1,
    "quantity": 2
  }'

# Get order by ID
curl http://localhost:8081/api/orders/1

# Get all orders
curl http://localhost:8081/api/orders
```

### Integration Testing

1. **RabbitMQ Monitoring**: Check message queues at http://localhost:15672
2. **Service Logs**: Monitor Docker logs for message processing
3. **End-to-End Flow**: Place order → Payment processing → Shipping arrangement

## 📋 API Documentation

### Orders REST API

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | Create new order |
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get order by ID |
| PUT | `/api/orders/{id}/status` | Update order status |

### Catalog SOAP API

- `getBookById(bookId: int): Book`
- `getAllBooks(): List<Book>`

### Payments Service

- `GET /health` - Health check
- `GET /payments/{orderId}` - Get payment details
- `GET /payments` - Get all payments

### Shipping Service

- `GET /health` - Health check
- `GET /shipments/{orderId}` - Get shipment details
- `GET /tracking/{trackingNumber}` - Track shipment

## 🔧 Configuration

### Environment Variables

```bash
# Orders Service
SERVER_PORT=8081
SPRING_APPLICATION_NAME=orders-service

# Payments/Shipping Services
PORT=3002
RABBITMQ_URL=amqp://localhost
NODE_ENV=production
```

### RabbitMQ Configuration

- **Host**: localhost:5672
- **Management UI**: http://localhost:15672
- **Credentials**: guest/guest
- **Queues**: payments_queue, shipping_queue
- **Exchanges**: payments_exchange, shipping_exchange

## 🏛️ SOA Principles Demonstrated

1. **Service Autonomy**: Each service operates independently
2. **Loose Coupling**: Services communicate via standardized interfaces
3. **Service Reusability**: Catalog service used by multiple consumers
4. **Abstraction**: Internal implementations hidden behind interfaces
5. **Composability**: Services composed via BPEL orchestration
6. **Discoverability**: UDDI registry for service discovery

## 📊 Monitoring & Observability

- **Health Checks**: All services include health endpoints
- **Logging**: Structured logging with service-specific levels
- **Metrics**: Spring Boot Actuator for orders service
- **Message Monitoring**: RabbitMQ management interface

## 🔒 Security

- **WS-Security**: UsernameToken/X.509 for SOAP services
- **OAuth2**: Spring Security for REST services
- **Input Validation**: Comprehensive validation on all endpoints
- **Error Handling**: Proper error responses without information leakage

## 🚀 Deployment

### Production Deployment

1. **Build all services**
   ```bash
   docker-compose build
   ```

2. **Deploy with orchestration**
   ```bash
   docker-compose up -d
   ```

3. **Scale services as needed**
   ```bash
   docker-compose up -d --scale payments-service=3
   ```

### Cloud Deployment

The services are containerized and can be deployed to:
- AWS ECS/Fargate
- Google Cloud Run
- Azure Container Instances
- Kubernetes clusters

## 📚 Documentation

- [SOA Design Document](design/soa_design.md)
- [Governance Policy](design/governance_policy.md)
- [BPEL Process Documentation](orchestration/bpel/)
- [Test Cases](tests/)
- [API Specifications](design/)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make changes with proper tests
4. Submit a pull request

## 📄 License

This project is part of CCS3411 SOA coursework. See individual service licenses for details.

## 📞 Support

For questions about this SOA implementation:
- Review the [design documents](design/)
- Check service-specific README files
- Examine the [plan](plan.md) for implementation details

---

**Note**: This is a comprehensive SOA demonstration project showing enterprise patterns for service decomposition, orchestration, and integration in a microservices architecture.