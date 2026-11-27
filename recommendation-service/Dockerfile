# Build Stage
FROM maven:3.9.4-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy parent pom
COPY ../pom.xml .
COPY ../recommendation-service/pom.xml ./recommendation-service/

# Copy source code
COPY ../recommendation-service/src ./recommendation-service/src

# Build service
WORKDIR /app/recommendation-service
RUN mvn clean package -DskipTests

# Runtime Stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy JAR from builder
COPY --from=builder /app/recommendation-service/target/*.jar app.jar

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8006/health || exit 1

EXPOSE 8006

ENTRYPOINT ["java", "-Xmx512m", "-Xms256m", "-jar", "app.jar"]
