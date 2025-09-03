# SOA & Microservices Coursework Plan for CCS3411

## Overview
This plan outlines the deliverables for the GlobalBooks Inc. SOA refactoring project. It covers all 16 tasks from the coursework, plus additional structure, testing, and reporting to ensure runnable implementation-grade artifacts. The project follows SOA principles, with services decomposed into Catalog (SOAP), Orders (REST), Payments, and Shipping, integrated via RabbitMQ and orchestrated with BPEL.

## Proposed Folder Structure
- `/design` - Design artifacts (SOA doc, WSDL, UDDI, governance policy)
- `/services/catalog-soap` - Java SOAP WAR for CatalogService
- `/services/orders-rest` - Spring Boot/Node.js REST for OrdersService
- `/services/payments` - PaymentsService with RabbitMQ integration
- `/services/shipping` - ShippingService with RabbitMQ integration
- `/integration/rabbitmq` - RabbitMQ configs (exchanges, queues)
- `/orchestration/bpel` - BPEL "PlaceOrder" process definitions and deployment
- `/config` - Security configs (WS-Security, OAuth2), build files
- `/tests` - SOAP UI, Postman, test data, screenshots
- `/report` - Reflective analysis, viva script/slides

## SOA Architecture Diagram
```mermaid
graph TD
    Client[Client Application] --> UDDI[UDDI Registry]
    UDDI --> Catalog[CatalogService<br/>SOAP Interface]
    UDDI --> Orders[OrdersService<br/>REST Interface<br/>OAuth2]
    Orders --> BPEL[BPEL Orchestrator<br/>"PlaceOrder" Process]
    BPEL --> Catalog
    BPEL --> Payments[PaymentsService]
    BPEL --> Shipping[ShippingService]
    Payments --> RabbitMQ[(RabbitMQ<br/>Async Messaging)]
    Shipping --> RabbitMQ
    Catalog -.-> WS_Security[WS-Security<br/>UsernameToken/X.509]
    Orders -.-> OAuth2[OAuth2<br/>Spring Security]
```

## Todo List
The following actionable steps correspond to the coursework tasks and additional requirements:
1. Create project folder structure as above.
2. Generate SOA design document explaining principles applied in decomposition (Task 1).
3. Discuss key benefit and primary challenge of the approach (Task 2).
4. Provide WSDL excerpt for CatalogService with operations, types, and bindings (Task 3).
5. Draft UDDI registry entry metadata for client discovery (Task 4).
6. Implement CatalogService SOAP endpoint in Java with sun-jaxws.xml and web.xml snippets (Task 5).
7. Explain testing of CatalogService using SOAP UI with test cases and assertions (Task 6).
8. Design OrdersService REST API with endpoints, sample JSON request/response, and JSON Schema (Task 7).
9. Outline "PlaceOrder" BPEL process definition (Task 8).
10. Explain BPEL deployment and testing on an engine like Apache ODE (Task 9).
11. Explain integration of PaymentsService and ShippingService via RabbitMQ with queue definitions (Task 10).
12. Describe error-handling and dead-letter routing strategy (Task 11).
13. Detail WS-Security configuration for CatalogService (UsernameToken or X.509) (Task 12).
14. Describe OAuth2 setup for OrdersService (Task 13).
15. Explain one QoS mechanism for reliable messaging (Task 14).
16. Draft governance policy with versioning, SLA targets, and deprecation plan (Task 15).
17. Explain deployment of all services to a cloud platform (Task 16).
18. Create test suites including SOAP UI project, Postman collection, BPEL logs, and RabbitMQ screenshots.
19. Generate reflective trade-off analysis report.
20. Create viva demo script and slides outline.
21. Add build configurations for Maven/Gradle (Java) and npm (Node.js) to make services runnable in VS Code.
22. Provide test data and example requests/responses for live demonstration.

Each step includes generating the artifact (code/config) and a clear explanation for viva defense.