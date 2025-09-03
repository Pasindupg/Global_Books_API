package com.globalbooks.orders;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the Global Books Orders REST service.
 * This class serves as the entry point for the Spring Boot application,
 * enabling auto-configuration and component scanning.
 */
@SpringBootApplication
public class OrdersApplication {

    private static final Logger logger = LoggerFactory.getLogger(OrdersApplication.class);

    public static void main(String[] args) {
        try {
            logger.info("Starting OrdersApplication...");
            SpringApplication.run(OrdersApplication.class, args);
            logger.info("OrdersApplication started successfully.");
        } catch (Exception e) {
            logger.error("Failed to start OrdersApplication: {}", e.getMessage(), e);
            throw e; // Re-throw to let Spring Boot handle it
        }
    }
}