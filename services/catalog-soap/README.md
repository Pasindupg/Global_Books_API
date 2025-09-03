# CatalogService SOAP Implementation (Task 5)

## Overview
This is a JAX-WS based SOAP web service for the CatalogService, packaged as a WAR file for deployment on a servlet container like Tomcat.

## Key Components
- **Book.java**: JAXB-annotated POJO for the Book entity.
- **CatalogService.java**: JAX-WS endpoint with @WebService annotations, providing getBookById and getAllBooks operations.
- **sun-jaxws.xml**: Configures the JAX-WS runtime to expose the service at /CatalogService.
- **web.xml**: Servlet configuration for the WSServlet to handle SOAP requests.
- **pom.xml**: Maven build with JAX-WS dependencies and plugins for WAR packaging and WSDL generation.

## Running the Service
1. Build with `mvn clean package`.
2. Deploy the generated WAR to Tomcat.
3. Access WSDL at http://localhost:8080/catalog-soap/CatalogService?wsdl.

## Explanation for Viva
The implementation uses JAX-WS for SOAP interoperability, with JAXB for XML serialization. sun-jaxws.xml specifies the endpoint mapping, while web.xml integrates with the servlet container. This setup ensures legacy compatibility and ease of integration with BPEL orchestrators.