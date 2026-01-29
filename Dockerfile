# Multi-stage build for Discovery Service
FROM maven:3.9.4-eclipse-temurin-21 AS builder

WORKDIR /build

# Copy project
COPY . .

# Build
RUN mvn clean package -DskipTests -q

# Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Install curl for health checks
RUN apk add --no-cache curl

# Copy built jar from builder
COPY --from=builder /build/target/*.jar /app/discovery-service.jar

# Expose port
EXPOSE 8761

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
  CMD curl -f http://localhost:8761/actuator/health || exit 1

# Run
ENTRYPOINT ["java"]
CMD ["-Xmx512m", "-Xms256m", "-XX:+UseG1GC", "-XX:MaxGCPauseMillis=200", \
     "-Dspring.profiles.active=docker", \
     "-jar", "discovery-service.jar"]
