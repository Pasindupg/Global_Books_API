# Multi-stage build for Java SOAP service
FROM maven:3.8.4-openjdk-11-slim AS build

WORKDIR /app
COPY pom.xml .
COPY src ./src

# Build the WAR file
RUN mvn clean package -DskipTests

# Runtime stage
FROM tomcat:9.0-jre11-slim

# Copy the built WAR file
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/CatalogService.war

# Expose port 8080
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/CatalogService?wsdl || exit 1

# Start Tomcat
CMD ["catalina.sh", "run"]