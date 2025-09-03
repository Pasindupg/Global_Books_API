# SOA Design Document

## Principles Applied in Decomposition (Task 1)

In decomposing the legacy Java monolith into independent services (Catalog, Orders, Payments, Shipping), the following SOA design principles were applied:

1. **Service Autonomy**: Each service operates independently with its own data store, allowing for separate deployment and scaling without affecting others. This ensures that updates to one service do not require redeploying the entire system.

2. **Loose Coupling**: Services communicate via standardized interfaces (SOAP for Catalog, REST for Orders) and asynchronous messaging (RabbitMQ), reducing dependencies and enabling easier maintenance and evolution.

3. **Service Reusability**: Services like Catalog can be reused by multiple clients, including the BPEL orchestrator and external partners, promoting efficiency and consistency.

4. **Abstraction**: Internal implementations are hidden behind interfaces, exposing only necessary operations and data, which simplifies client interactions and protects service internals.

5. **Composability**: Services are composed via BPEL for the "PlaceOrder" workflow, enabling complex business processes without hardcoding logic in individual services.

6. **Discoverability**: UDDI registry enables dynamic service discovery, allowing clients to find and bind to services at runtime.

7. **Governance**: Policies for versioning, SLAs, and security ensure consistent management and compliance across the ecosystem.

## Rationale

The monolith's tight coupling caused scalability issues during peak loads, such as holiday promotions, leading to full regression tests and downtime for minor changes. Decomposition into SOA services allows horizontal scaling of individual components, improves fault isolation, and enhances maintainability. This aligns with SOA best practices for enterprise systems, ensuring modularity, interoperability, and agility in a global e-commerce context.

**Explanation for Viva**: This decomposition follows the SOA reference model, where services are the building blocks. Autonomy prevents cascading failures, loose coupling supports evolution, and governance ensures reliability. In the viva, I can demonstrate how this addresses the scenario's challenges, such as load handling and partner integration.