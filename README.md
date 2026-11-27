# 🚀 Real-Time Social Media Platform

**An Enterprise-Grade Microservices Social Media Platform**

A production-ready, full-featured social media platform demonstrating advanced Spring Boot development, real-time capabilities, AI recommendations, and cloud-native architecture.

---

## 🎯 Key Features

### **Core Social Features**
- ✅ User Management & Authentication (OAuth2 + JWT)
- ✅ Post Creation, Editing, Deletion with Rich Media
- ✅ Real-time Messaging (WebSocket-based)
- ✅ Activity Feed with Smart Algorithm
- ✅ Trending Content Discovery
- ✅ User Search with Elasticsearch
- ✅ Follow/Unfollow System
- ✅ Likes, Comments, Share Tracking

### **Advanced Technologies**
- ✅ **Microservices Architecture** (8 Independent Services)
- ✅ **Real-time Updates** (WebSocket + Server-Sent Events)
- ✅ **Elasticsearch** (Full-text Search & Analytics)
- ✅ **Redis** (Caching & Session Management)
- ✅ **Apache Kafka** (Event-Driven Architecture)
- ✅ **GraphQL API** (Modern Query Language)
- ✅ **ML Recommendations** (Personalized Content)
- ✅ **OAuth2 & JWT** (Enterprise Security)

### **DevOps & Infrastructure**
- ✅ Docker Containerization
- ✅ Docker Compose Orchestration
- ✅ Kubernetes-Ready Manifests
- ✅ Health Checks & Metrics
- ✅ Cloud Deployment Ready (AWS/GCP/Azure)
- ✅ CI/CD Pipeline Integration

---

## 🏗️ Architecture

### **8 Microservices**

```
┌─────────────────────────────────────────────────────────────┐
│                     API Gateway (Port 8080)                 │
│            (Routing, Rate Limiting, Auth Filter)            │
└────────┬────────┬────────┬─────────┬──────────┬──────────────┘
         │        │        │         │          │
    ┌────▼──┐ ┌───▼──┐ ┌──▼───┐ ┌──▼──┐ ┌───▼────┐ ┌───────────┐
    │ User  │ │ Post │ │ Feed │ │Msg  │ │ Search │ │Recommend  │
    │Service│ │Service│ │Service│ │Service│ │ Service  │ │ Service   │
    └────┬──┘ └───┬──┘ └──┬───┘ └──┬──┘ └───┬────┘ └─────┬─────┘
         │        │       │        │         │            │
         └────────┼───────┼────────┼─────────┴────────────┘
                  │
         ┌────────▼────────┐
         │   Notification  │
         │    Service      │
         └─────────────────┘

         ┌──────────────────────────────────────┐
         │      Infrastructure & Services      │
         ├──────────────────────────────────────┤
         │ Apache Kafka (Event Streaming)       │
         │ PostgreSQL (Data Persistence)        │
         │ Elasticsearch (Search Engine)        │
         │ Redis (Cache & Session Store)        │
         │ Zookeeper (Kafka Coordination)       │
         └──────────────────────────────────────┘
```

### **Service Responsibilities**

| Service | Port | Purpose |
|---------|------|---------|
| **API Gateway** | 8080 | Entry point, routing, auth |
| **User Service** | 8001 | User profiles, auth, following |
| **Post Service** | 8002 | Create, edit, delete posts |
| **Feed Service** | 8003 | Personalized feed algorithm |
| **Messaging Service** | 8004 | Real-time WebSocket messaging |
| **Search Service** | 8005 | Elasticsearch integration |
| **Recommendation Service** | 8006 | ML-based content suggestions |
| **Notification Service** | 8007 | Real-time notifications |

---

## 💻 Technology Stack

### **Backend**
- **Framework**: Spring Boot 3.3.4
- **Language**: Java 17
- **Build**: Maven
- **JPA**: Hibernate

### **Data & Caching**
- **Database**: PostgreSQL 15
- **Search**: Elasticsearch 8.11
- **Cache**: Redis 7
- **In-Memory**: H2 (Testing)

### **Messaging & Events**
- **Message Broker**: Apache Kafka 3.6
- **Coordination**: Zookeeper
- **Event Serialization**: Jackson (JSON)

### **APIs & Communication**
- **REST**: Spring Web MVC
- **GraphQL**: Spring for GraphQL
- **WebSocket**: Spring WebSocket
- **Real-time**: Server-Sent Events (SSE)

### **Security**
- **Authentication**: OAuth2 Resource Server
- **Tokens**: JWT (JJWT 0.12.3)
- **Authorization**: Role-Based Access Control (RBAC)

### **Monitoring & Logging**
- **Metrics**: Micrometer
- **Logging**: SLF4J + Logback
- **API Docs**: Springdoc OpenAPI (Swagger UI)

### **Testing**
- **Unit Tests**: JUnit 5
- **Mocking**: Mockito
- **Integration Tests**: TestContainers
- **Spring Test**: Spring Test Framework

### **Containerization**
- **Container**: Docker
- **Orchestration**: Docker Compose
- **Registry**: Docker Hub compatible
- **K8s**: Kubernetes-ready

---

## 📁 Project Structure

```
social-media-platform/
│
├── user-service/
│   ├── src/main/java/com/padmanava/userservice/
│   │   ├── controller/          # REST endpoints
│   │   ├── service/             # Business logic
│   │   ├── repository/          # Data access layer
│   │   ├── entity/              # JPA entities
│   │   ├── dto/                 # Request/Response DTOs
│   │   ├── config/              # Spring configurations
│   │   ├── security/            # Security filters
│   │   ├── event/               # Event definitions
│   │   └── exception/           # Custom exceptions
│   ├── src/main/resources/
│   │   └── application.yml
│   ├── pom.xml
│   └── Dockerfile
│
├── post-service/                # Similar structure
├── feed-service/                # Similar structure
├── messaging-service/           # WebSocket, real-time
├── search-service/              # Elasticsearch integration
├── recommendation-service/      # ML recommendations
├── notification-service/        # Kafka consumer
├── api-gateway/                 # Spring Cloud Gateway
│
├── pom.xml (parent)
├── docker-compose.yml           # Full stack orchestration
├── README.md                     # This file
├── SETUP.md                      # Installation guide
├── QUICK_START.md              # Quick start guide
├── ARCHITECTURE.md             # Detailed architecture
├── API_REFERENCE.md            # Complete API docs
├── DEPLOYMENT.md               # Cloud deployment
└── k8s/                         # Kubernetes manifests
    ├── namespace.yml
    ├── configmap.yml
    ├── secrets.yml
    ├── statefulsets.yml        # Kafka, Zookeeper
    └── deployments/
        ├── user-service-deployment.yml
        ├── post-service-deployment.yml
        └── ...
```

---

## 🚀 Quick Start (Docker Compose)

### **Prerequisites**
- Docker 20.10+
- Docker Compose 2.0+
- Git

### **Installation**

```bash
# Clone repository
git clone https://github.com/padmanava/social-media-platform.git
cd social-media-platform

# Build all services
mvn clean package -DskipTests

# Start all services
docker-compose up -d

# Wait 60 seconds for all services to initialize
sleep 60

# Check service health
curl http://localhost:8080/health
```

### **Access Points**

| Service | URL | Purpose |
|---------|-----|---------|
| API Gateway | http://localhost:8080 | Main API entry |
| User Service | http://localhost:8001 | User management |
| Post Service | http://localhost:8002 | Post management |
| Feed Service | http://localhost:8003 | Feed operations |
| Messaging | ws://localhost:8004 | WebSocket |
| Search | http://localhost:8005 | Search queries |
| Recommendations | http://localhost:8006 | Suggestions |
| Notifications | http://localhost:8007 | Notifications |
| Swagger UI | http://localhost:8080/swagger-ui.html | API Docs |
| Kafka UI | http://localhost:8888 | Kafka Admin |

---

## 📊 Database Schema

### **User Service Database** (PostgreSQL 5432)
```sql
users
├── id (PK)
├── username (UNIQUE)
├── email (UNIQUE)
├── password (encrypted)
├── full_name
├── bio
├── profile_image
├── cover_image
├── followers_count
├── following_count
├── verified (boolean)
├── active (boolean)
├── created_at
├── updated_at
├── version (optimistic locking)
└── Indices: username, email, verified

user_roles (ElementCollection)
├── user_id (FK)
└── role

user_interests (ElementCollection)
├── user_id (FK)
└── interest
```

### **Post Service Database** (PostgreSQL 5433)
```sql
posts
├── id (PK)
├── user_id (FK to User Service)
├── content (TEXT)
├── image_url
├── likes_count
├── comments_count
├── shares_count
├── is_public (boolean)
├── created_at
├── updated_at
├── version
└── Indices: user_id, created_at

comments
├── id (PK)
├── post_id (FK)
├── user_id (FK)
├── content (TEXT)
├── created_at
└── Indices: post_id, user_id

likes
├── id (PK)
├── post_id (FK)
├── user_id (FK)
├── UNIQUE(post_id, user_id)
└── created_at
```

---

## 🔐 Security Architecture

### **Authentication Flow**

```
User Login
   │
   ▼
API Gateway
   │
   ├─► JWT Validation Filter
   │   └─ Decode & Verify Token
   │
   ├─ Valid? ─► Route to Service ──► Protected Resources
   │  │
   │  └─ Invalid? ───► 401 Unauthorized Response
   │
▼
Request interceptor adds User Context
   │
   ▼
Service Layer Authorization
   └─ RBAC-based access control
```

### **Token Structure**

```json
{
  "sub": "username",
  "userId": 123,
  "roles": ["ROLE_USER", "ROLE_VERIFIED"],
  "iat": 1700000000,
  "exp": 1700086400
}
```

### **Security Features**
- ✅ OAuth2 Resource Server
- ✅ JWT Token Validation
- ✅ Password Encryption (BCrypt)
- ✅ Role-Based Access Control (RBAC)
- ✅ Credential Scope Management
- ✅ HTTPS Ready (reverse proxy)

---

## 📡 API Examples

### **User Management**

```bash
# Register new user
POST /api/v1/users/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "SecurePass123!",
  "fullName": "John Doe",
  "bio": "Software engineer and tech enthusiast",
  "interests": ["Java", "AI", "DevOps"]
}

# Response (201 Created)
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "fullName": "John Doe",
  "bio": "Software engineer and tech enthusiast",
  "followersCount": 0,
  "followingCount": 0,
  "verified": false,
  "createdAt": "2024-01-15T10:30:00"
}
```

### **Post Operations**

```bash
# Create a new post
POST /api/v1/posts
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json

{
  "content": "Just launched my new project! Check it out 🚀",
  "imageUrl": "https://cdn.example.com/image.jpg",
  "isPublic": true
}

# Get user feed
GET /api/v1/feed?page=0&size=20
Authorization: Bearer <JWT_TOKEN>

# Search users
GET /api/v1/users/search?query=john&page=0&size=10

# Get trending posts
GET /api/v1/posts/trending?page=0&size=10
```

### **WebSocket Messaging**

```javascript
// Connect to messaging service
const socket = new WebSocket('ws://localhost:8004/ws/chat');

// Send message
socket.send(JSON.stringify({
  recipientId: 123,
  content: "Hello! How are you?",
  timestamp: new Date().toISOString()
}));

// Receive real-time message
socket.onmessage = (event) => {
  const message = JSON.parse(event.data);
  console.log('New message from', message.senderId, ':', message.content);
};
```

---

## 📊 Real-time Features

### **WebSocket Channels**

```
ws://localhost:8004/ws/chat/{userId}
└─ Personal messaging channel

ws://localhost:8004/ws/notifications/{userId}
└─ Real-time notifications

ws://localhost:8004/ws/feed/{userId}
└─ Live feed updates
```

### **Event Flow (Kafka)**

```
Post Created
   │
   ▼
Post Service publishes: post.created.event
   │
   ├─► Feed Service (updates feed)
   ├─► Search Service (indexes in Elasticsearch)
   ├─► Recommendation Service (ML algorithm)
   └─► Notification Service (notifies followers)
```

---

## 🧪 Testing

### **Test Coverage**

Each service includes:
- ✅ Unit Tests (Service & Repository layers)
- ✅ Integration Tests (Controller & Database)
- ✅ Kafka Testing (Event publishing/consuming)
- ✅ WebSocket Testing (Real-time functionality)
- ✅ Cache Testing (Redis operations)

### **Run Tests**

```bash
# All services
mvn clean test

# Single service
cd user-service
mvn test

# With coverage
mvn clean test jacoco:report
```

---

## 🐳 Docker Deployment

### **Build & Push Images**

```bash
# Build all images
mvn clean package -DskipTests
docker build -t padmanava/social-platform-user-service:1.0.0 ./user-service
docker build -t padmanava/social-platform-post-service:1.0.0 ./post-service
# ... repeat for all services

# Push to Docker Hub
docker push padmanava/social-platform-user-service:1.0.0
docker push padmanava/social-platform-post-service:1.0.0
# ... etc
```

### **Docker Compose Stack**

```bash
# Start all services (11 containers)
docker-compose up -d

# Monitor logs
docker-compose logs -f

# Check service health
docker-compose ps

# Stop all services
docker-compose down

# Remove all data
docker-compose down -v
```

---

## ☸️ Kubernetes Deployment

### **Deploy to Kubernetes**

```bash
# Create namespace
kubectl apply -f k8s/namespace.yml

# Deploy infrastructure (Kafka, PostgreSQL, Redis, Elasticsearch)
kubectl apply -f k8s/statefulsets.yml

# Deploy microservices
kubectl apply -f k8s/deployments/

# Check deployment status
kubectl get pods -n social-media

# Access services via port-forward
kubectl port-forward -n social-media svc/api-gateway 8080:8080
```

---

## 📈 Performance & Scalability

### **Caching Strategy**

| Data | Cache | TTL | Strategy |
|------|-------|-----|----------|
| User Profiles | Redis | 1 hour | Cache-Aside |
| Trending Posts | Redis | 10 min | Write-Through |
| Search Results | Redis | 15 min | Cache-Aside |
| Feed Items | Redis | 5 min | Cache-Aside |

### **Database Optimization**

```sql
-- Indices for common queries
CREATE INDEX idx_username ON users(username);
CREATE INDEX idx_created_at ON posts(created_at DESC);
CREATE INDEX idx_user_id_created ON posts(user_id, created_at DESC);
```

### **Kafka Partitioning**

```
Topic: post.events
├─ Partitions: 6
├─ Replication Factor: 2
└─ Retention: 7 days

Topic: notification.events
├─ Partitions: 3
├─ Replication Factor: 2
└─ Retention: 1 day
```

---

## 🔄 CI/CD Pipeline

### **GitHub Actions Workflow**

```yaml
name: Build & Deploy
on: [push, pull_request]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - uses: actions/setup-java@v3
        with:
          java-version: '17'
      - run: mvn clean package
      - run: docker build -t social-platform:${{ github.sha }} .
      - run: docker push social-platform:${{ github.sha }}
```

---

## 📚 Additional Documentation

- 📖 [SETUP.md](./SETUP.md) - Detailed installation guide
- 🚀 [QUICK_START.md](./QUICK_START.md) - Quick start guide
- 🏗️ [ARCHITECTURE.md](./ARCHITECTURE.md) - Deep architecture dive
- 📋 [API_REFERENCE.md](./API_REFERENCE.md) - Complete API documentation
- ☸️ [DEPLOYMENT.md](./DEPLOYMENT.md) - Cloud deployment guide

---

## 🎓 Learning Resources

This project demonstrates:

**Advanced Spring Boot**
- Microservices architecture
- Spring Cloud integration
- WebSocket & real-time features
- Security & OAuth2
- Testing & mocking

**Distributed Systems**
- Event-driven architecture
- Message queues (Kafka)
- Distributed caching (Redis)
- Full-text search (Elasticsearch)
- Database transactions

**DevOps**
- Docker containerization
- Orchestration (Docker Compose, Kubernetes)
- CI/CD pipelines
- Monitoring & logging
- Cloud deployment

---

## 🤝 Contributing

This is a portfolio project demonstrating enterprise-grade development patterns. Feel free to:
- Review the code for best practices
- Extend features
- Deploy to your cloud platform
- Use as a learning reference

---

## 📝 License

MIT License - Use freely for educational and commercial purposes

---

## 🌟 Portfolio Value

This project effectively demonstrates:

✅ **Full-Stack Expertise**
- Backend (8 microservices)
- API Design (REST + GraphQL)
- Real-time systems (WebSockets)
- Database design (PostgreSQL, Elasticsearch)
- Caching strategies (Redis)

✅ **Enterprise Architecture**
- Microservices design
- Event-driven architecture
- SOLID principles
- Design patterns
- Security best practices

✅ **DevOps Proficiency**
- Docker & containerization
- Kubernetes orchestration
- Cloud deployment
- CI/CD integration
- Infrastructure as code

✅ **Production Readiness**
- Comprehensive testing
- Error handling & logging
- Performance optimization
- Monitoring & metrics
- Documentation excellence

---

**Ready to hire? This project showcases the skills of a senior backend engineer!** 🚀

---

*Last Updated: January 2024*  
*Author: Padmanava*  
*Repository: [GitHub](https://github.com/padmanava/social-media-platform)*
