# Multi-stage build for Spring Boot REST service
FROM maven:3.8.4-openjdk-11-slim AS build

WORKDIR /app
COPY pom.xml .
COPY src ./src

# Build the JAR file
RUN mvn clean package -DskipTests

# Runtime stage
FROM openjdk:11-jre-slim

WORKDIR /app

# Copy the built JAR file
COPY --from=build /app/target/*.jar app.jar

# Expose port 8081
EXPOSE 8081

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8081/api/orders || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]