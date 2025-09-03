# Viva Demo Script and Slides Outline

## Slides Outline
1. **Introduction**: GlobalBooks SOA Refactoring Overview
   - Scenario, services, technologies
2. **SOA Principles**: Decomposition rationale (Task 1)
3. **Architecture Diagram**: Services, interfaces, integration
4. **CatalogService**: WSDL, Java implementation, testing (Tasks 3,5,6)
5. **OrdersService**: REST API design (Task 7)
6. **Orchestration**: BPEL "PlaceOrder" process (Task 8)
7. **Integration**: RabbitMQ, security (Tasks 10,12,13)
8. **Governance**: Policy, SLAs (Task 15)
9. **Trade-offs**: Benefits vs. challenges (Task 2)
10. **Demo**: Live demonstration
11. **Conclusion**: Lessons learned

## Demo Script
- **Step 1**: Start CatalogService (mvn tomcat7:run)
- **Step 2**: Test SOAP endpoint with SOAP UI (show requests/responses)
- **Step 3**: Deploy BPEL to Apache ODE
- **Step 4**: Invoke "PlaceOrder" process (show orchestration)
- **Step 5**: Demonstrate RabbitMQ queues for Payments/Shipping
- **Step 6**: Show OAuth2 flow for OrdersService
- **Step 7**: Discuss error handling and QoS

## Key Points for Viva Defense
- Explain each SOA principle with examples.
- Demonstrate runnable code with test data.
- Highlight security configs and governance.
- Discuss scalability under load simulation.