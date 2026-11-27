# Setup Guide - Real-Time Social Media Platform

## Prerequisites

- Java 17 JDK
- Maven 3.9+
- Docker 20.10+
- Docker Compose 2.0+
- PostgreSQL 15+ (or use Docker)
- Elasticsearch 8.11+ (or use Docker)
- Redis 7+ (or use Docker)
- Apache Kafka 3.6+ (or use Docker)

## Installation Steps

### 1. Clone Repository
```bash
git clone https://github.com/padmanava/social-media-platform.git
cd social-media-platform
```

### 2. Build All Services
```bash
mvn clean package -DskipTests
```

### 3. Create application.yml Files

Each service needs an `application.yml` file. Create them in:
- `user-service/src/main/resources/application.yml`
- `post-service/src/main/resources/application.yml`
- `feed-service/src/main/resources/application.yml`
- `messaging-service/src/main/resources/application.yml`
- `search-service/src/main/resources/application.yml`
- `recommendation-service/src/main/resources/application.yml`
- `notification-service/src/main/resources/application.yml`
- `api-gateway/src/main/resources/application.yml`

#### User Service (application.yml)
```yaml
spring:
  application:
    name: user-service
  jpa:
    hibernate:
      ddl-auto: update
  datasource:
    url: jdbc:postgresql://localhost:5432/social_media_users
    username: postgres
    password: postgres123
  redis:
    host: localhost
    port: 6379
  kafka:
    bootstrap-servers: localhost:9092

server:
  port: 8001

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### Post Service (application.yml)
```yaml
spring:
  application:
    name: post-service
  jpa:
    hibernate:
      ddl-auto: update
  datasource:
    url: jdbc:postgresql://localhost:5433/social_media_posts
    username: postgres
    password: postgres123
  redis:
    host: localhost
    port: 6379
  kafka:
    bootstrap-servers: localhost:9092

server:
  port: 8002

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### Feed Service (application.yml)
```yaml
spring:
  application:
    name: feed-service
  redis:
    host: localhost
    port: 6379
  kafka:
    bootstrap-servers: localhost:9092

server:
  port: 8003

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### Messaging Service (application.yml)
```yaml
spring:
  application:
    name: messaging-service
  redis:
    host: localhost
    port: 6379
  kafka:
    bootstrap-servers: localhost:9092
  websocket:
    allow-origins: "*"

server:
  port: 8004

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### Search Service (application.yml)
```yaml
spring:
  application:
    name: search-service
  elasticsearch:
    rest:
      uris: http://localhost:9200
  kafka:
    bootstrap-servers: localhost:9092

server:
  port: 8005

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### Recommendation Service (application.yml)
```yaml
spring:
  application:
    name: recommendation-service
  redis:
    host: localhost
    port: 6379
  kafka:
    bootstrap-servers: localhost:9092

server:
  port: 8006

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### Notification Service (application.yml)
```yaml
spring:
  application:
    name: notification-service
  kafka:
    bootstrap-servers: localhost:9092
  redis:
    host: localhost
    port: 6379

server:
  port: 8007

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

#### API Gateway (application.yml)
```yaml
spring:
  application:
    name: api-gateway
  redis:
    host: localhost
    port: 6379
  cloud:
    gateway:
      routes:
        - id: user-service
          uri: http://localhost:8001
          predicates:
            - Path=/api/v1/users/**
        - id: post-service
          uri: http://localhost:8002
          predicates:
            - Path=/api/v1/posts/**
        - id: feed-service
          uri: http://localhost:8003
          predicates:
            - Path=/api/v1/feed/**
        - id: messaging-service
          uri: http://localhost:8004
          predicates:
            - Path=/api/v1/messages/**,/ws/**
        - id: search-service
          uri: http://localhost:8005
          predicates:
            - Path=/api/v1/search/**
        - id: recommendation-service
          uri: http://localhost:8006
          predicates:
            - Path=/api/v1/recommendations/**

server:
  port: 8080

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

### 4. Start Infrastructure (Docker Compose)

```bash
# Start all services
docker-compose up -d

# Wait 60 seconds for all services to initialize
sleep 60

# Verify services are running
docker-compose ps

# Check logs
docker-compose logs -f
```

### 5. Run Services Locally (Development)

#### Option A: Using Docker Compose (Recommended)
```bash
docker-compose up -d
# All services run in containers
```

#### Option B: Run Individually
```bash
# Terminal 1 - User Service
cd user-service
mvn spring-boot:run

# Terminal 2 - Post Service
cd post-service
mvn spring-boot:run

# Terminal 3 - Feed Service
cd feed-service
mvn spring-boot:run

# Terminal 4 - Messaging Service
cd messaging-service
mvn spring-boot:run

# Terminal 5 - Search Service
cd search-service
mvn spring-boot:run

# Terminal 6 - Recommendation Service
cd recommendation-service
mvn spring-boot:run

# Terminal 7 - Notification Service
cd notification-service
mvn spring-boot:run

# Terminal 8 - API Gateway
cd api-gateway
mvn spring-boot:run
```

## Verification

### Check Services Health
```bash
# API Gateway
curl http://localhost:8080/health

# User Service
curl http://localhost:8001/health

# Post Service
curl http://localhost:8002/health

# Feed Service
curl http://localhost:8003/health

# Messaging Service
curl http://localhost:8004/health

# Search Service
curl http://localhost:8005/health

# Recommendation Service
curl http://localhost:8006/health

# Notification Service
curl http://localhost:8007/health
```

### Access Swagger UI
```
http://localhost:8080/swagger-ui.html
```

### Check Kafka Topics
```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --list
```

### Check Redis
```bash
docker exec -it redis redis-cli
> ping
> KEYS *
```

### Check Elasticsearch
```bash
curl http://localhost:9200/_cluster/health
```

### Check PostgreSQL
```bash
docker exec -it postgres-user-service psql -U postgres -d social_media_users -c "\dt"
```

## Stopping Services

```bash
# Stop all services
docker-compose down

# Stop and remove all data
docker-compose down -v

# View logs after stopping
docker-compose logs

# Stop individual service
docker-compose stop user-service
```

## Troubleshooting

### Services Not Starting
```bash
# Check logs
docker-compose logs user-service

# Restart services
docker-compose restart

# Full reset
docker-compose down -v && docker-compose up -d
```

### Database Connection Issues
```bash
# Check PostgreSQL is running
docker-compose logs postgres-user-service

# Verify database credentials in application.yml
# Default: postgres / postgres123
```

### Kafka Connection Issues
```bash
# Check Kafka is running
docker-compose logs kafka

# Check Zookeeper
docker-compose logs zookeeper

# Test connection
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --list
```

### Redis Connection Issues
```bash
# Check Redis is running
docker-compose logs redis

# Test connection
docker exec redis redis-cli ping
```

### Port Already in Use
```bash
# Kill process using port (Linux/Mac)
lsof -ti:8080 | xargs kill

# Kill process using port (Windows)
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

## Next Steps

1. Review the [README.md](./README.md) for feature overview
2. Check [QUICK_START.md](./QUICK_START.md) for API examples
3. Read [ARCHITECTURE.md](./ARCHITECTURE.md) for design details
4. Explore [API_REFERENCE.md](./API_REFERENCE.md) for complete API docs

## Support

For issues or questions:
1. Check the logs: `docker-compose logs <service-name>`
2. Review application configuration
3. Verify all prerequisites are installed
4. Check GitHub issues for similar problems

---

**Happy coding! 🚀**
