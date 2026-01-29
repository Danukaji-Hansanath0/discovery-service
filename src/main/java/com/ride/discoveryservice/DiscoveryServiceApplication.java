package com.ride.discoveryservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.core.env.Environment;

/**
 * Discovery Service (Eureka Server) Application.
 * Provides service registration and discovery for all microservices.
 *
 * Key Features:
 * - Service Registry: Maintains registry of all running services
 * - Health Monitoring: Tracks service health and availability
 * - Load Balancing Support: Enables client-side load balancing
 * - High Availability: Supports multi-node Eureka clusters
 * - Security: Basic authentication with role-based access control
 *
 * Endpoints:
 * - Dashboard: http://localhost:8761/eureka/web/
 * - API: http://localhost:8761/eureka/apps
 * - Health: http://localhost:8761/actuator/health
 *
 * Profiles:
 * - dev: Development configuration with relaxed security
 * - prod: Production configuration with strict security
 */
@Slf4j
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServiceApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(DiscoveryServiceApplication.class);
        Environment env = app.run(args).getEnvironment();

        log.info("========================================");
        log.info("Discovery Service (Eureka) Started");
        log.info("========================================");
        log.info("Active Profiles: {}", String.join(",", env.getActiveProfiles()));
        log.info("Server Port: {}", env.getProperty("server.port"));
        log.info("Eureka Hostname: {}", env.getProperty("eureka.instance.hostname"));
        log.info("Dashboard URL: http://{}:{}/eureka/web/",
            env.getProperty("eureka.instance.hostname"),
            env.getProperty("server.port"));
        log.info("========================================");
    }
}

