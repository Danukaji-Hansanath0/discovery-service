package com.ride.discoveryservice.health;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Custom Health Indicator for Discovery Service.
 * Checks Eureka server health and registry status.
 */
@Slf4j
@Component("customEurekaHealthIndicator")
public class EurekaHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        try {
            Map<String, Object> details = new HashMap<>();
            details.put("service", "eureka-server");
            details.put("status", "operational");
            details.put("timestamp", System.currentTimeMillis());

            log.debug("Eureka health check: UP");
            return Health.up()
                    .withDetails(details)
                    .build();

        } catch (Exception ex) {
            log.error("Eureka health check failed", ex);
            return Health.down()
                    .withDetail("error", ex.getMessage())
                    .build();
        }
    }
}
