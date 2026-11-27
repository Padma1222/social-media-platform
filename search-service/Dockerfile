# Build Stage
FROM maven:3.9.4-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy parent pom
COPY ../pom.xml .
COPY ../search-service/pom.xml ./search-service/

# Copy source code
COPY ../search-service/src ./search-service/src

# Build service
WORKDIR /app/search-service
RUN mvn clean package -DskipTests

# Runtime Stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy JAR from builder
COPY --from=builder /app/search-service/target/*.jar app.jar

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8005/health || exit 1

EXPOSE 8005

ENTRYPOINT ["java", "-Xmx512m", "-Xms256m", "-jar", "app.jar"]
