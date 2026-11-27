# Quick Start - Real-Time Social Media Platform

**Get the Social Media Platform running in 5 minutes!**

## 🚀 Fastest Way: Docker Compose

```bash
# 1. Clone & enter directory
git clone https://github.com/padmanava/social-media-platform.git
cd social-media-platform

# 2. Build services
mvn clean package -DskipTests

# 3. Start everything
docker-compose up -d

# 4. Wait 60 seconds for services to initialize
sleep 60

# 5. Test the API
curl http://localhost:8080/health
```

**All 8 microservices now running! 🎉**

---

## 📋 Service Endpoints

| Service | Endpoint | Port |
|---------|----------|------|
| API Gateway | http://localhost:8080 | 8080 |
| User Service | http://localhost:8001 | 8001 |
| Post Service | http://localhost:8002 | 8002 |
| Feed Service | http://localhost:8003 | 8003 |
| Messaging | http://localhost:8004 | 8004 |
| Search | http://localhost:8005 | 8005 |
| Recommendations | http://localhost:8006 | 8006 |
| Notifications | http://localhost:8007 | 8007 |

---

## 🧪 Quick API Tests

### 1. Register a User

```bash
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john@example.com",
    "password": "SecurePass123!",
    "fullName": "John Doe",
    "bio": "Software engineer",
    "interests": ["Java", "Spring", "AI"]
  }'
```

**Response:**
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "fullName": "John Doe",
  "bio": "Software engineer",
  "followersCount": 0,
  "followingCount": 0,
  "verified": false,
  "createdAt": "2024-01-15T10:30:00"
}
```

### 2. Get User by ID

```bash
curl http://localhost:8080/api/v1/users/1
```

### 3. Search Users

```bash
curl "http://localhost:8080/api/v1/users/search?query=john&page=0&size=10"
```

### 4. Get Trending Users

```bash
curl "http://localhost:8080/api/v1/users/trending?page=0&size=10"
```

### 5. Create a Post

```bash
curl -X POST http://localhost:8080/api/v1/posts \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "content": "Just launched my new project! Check it out 🚀",
    "imageUrl": "https://cdn.example.com/image.jpg",
    "isPublic": true
  }'
```

### 6. Get User Feed

```bash
curl "http://localhost:8080/api/v1/feed?page=0&size=20"
```

### 7. Search Content

```bash
curl "http://localhost:8080/api/v1/search?query=spring+boot&page=0&size=10"
```

### 8. Get Recommendations

```bash
curl "http://localhost:8080/api/v1/recommendations/users?userId=1&limit=5"
```

---

## 🔌 WebSocket Connection

Connect to real-time messaging:

```javascript
// Open WebSocket connection
const socket = new WebSocket('ws://localhost:8080/ws/chat/1');

// Send message
socket.send(JSON.stringify({
  recipientId: 2,
  content: "Hello! How are you?",
  timestamp: new Date().toISOString()
}));

// Receive messages
socket.onmessage = (event) => {
  const message = JSON.parse(event.data);
  console.log('Message from', message.senderId, ':', message.content);
};

// Handle connection closed
socket.onclose = () => {
  console.log('Connection closed');
};
```

---

## 📊 Infrastructure Status

### Check All Services Running

```bash
# View all containers
docker-compose ps

# View logs
docker-compose logs

# View specific service logs
docker-compose logs user-service
```

### Database Connections

```bash
# User Service DB
psql -h localhost -p 5432 -U postgres -d social_media_users

# Post Service DB
psql -h localhost -p 5433 -U postgres -d social_media_posts
```

### Kafka Topics

```bash
# List topics
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --list

# Monitor topic
docker exec kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic post.events --from-beginning
```

### Redis

```bash
# Connect to Redis
docker exec -it redis redis-cli

# Check keys
KEYS *

# Monitor activity
MONITOR
```

### Elasticsearch

```bash
# Check cluster health
curl http://localhost:9200/_cluster/health

# List indices
curl http://localhost:9200/_cat/indices

# Search
curl -X GET http://localhost:9200/users/_search
```

---

## 🧰 Useful Commands

```bash
# Stop all services
docker-compose down

# Stop and remove data
docker-compose down -v

# Restart specific service
docker-compose restart user-service

# View real-time logs
docker-compose logs -f

# Rebuild services
mvn clean package -DskipTests
docker-compose up -d --build

# Check health of all services
for port in 8001 8002 8003 8004 8005 8006 8007 8080; do
  echo "Port $port: $(curl -s -o /dev/null -w '%{http_code}' http://localhost:$port/health)"
done
```

---

## 📚 API Documentation

### Swagger UI

Access complete API documentation at:
```
http://localhost:8080/swagger-ui.html
```

### GraphQL Playground (if enabled)

```
http://localhost:8080/graphql
```

---

## 🔐 Authentication

### Generate JWT Token

```bash
# Most endpoints are public in development
# In production, use OAuth2 flow to get token:

curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "SecurePass123!"
  }'
```

### Use Token

```bash
# Add Authorization header
curl -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  http://localhost:8080/api/v1/users/1
```

---

## 🐛 Common Issues

### Services won't start
```bash
# Check logs
docker-compose logs

# Reset everything
docker-compose down -v
docker system prune -a
mvn clean package -DskipTests
docker-compose up -d
```

### Port already in use
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -ti:8080 | xargs kill -9
```

### Database connection failed
```bash
# Check PostgreSQL
docker-compose logs postgres-user-service

# Verify credentials in application.yml
# Default: postgres / postgres123
```

### Out of memory
```bash
# Increase Docker memory limit in Docker Desktop settings
# Or restart with more resources
docker-compose down
docker-compose up -d
```

---

## 📖 Next Steps

1. **Explore the README** - Feature overview and architecture
2. **Review API Docs** - Full endpoint documentation
3. **Check SETUP.md** - Detailed installation guide
4. **Read ARCHITECTURE.md** - Deep dive into design
5. **Deploy to Cloud** - See DEPLOYMENT.md

---

## 🎓 Learning Resources

This platform demonstrates:

- ✅ **Microservices Architecture** - 8 independent services
- ✅ **Event-Driven Design** - Kafka integration
- ✅ **Real-time Features** - WebSockets
- ✅ **Caching Strategies** - Redis optimization
- ✅ **Full-Text Search** - Elasticsearch
- ✅ **Security** - OAuth2 & JWT
- ✅ **Testing** - JUnit 5 & Mockito
- ✅ **DevOps** - Docker & Kubernetes ready

---

## 📞 Support

Having issues? Check:

1. Logs: `docker-compose logs <service>`
2. Health endpoints: `curl http://localhost:8001/health`
3. GitHub Issues
4. README.md FAQ section

---

**You're all set! Start building! 🚀**

---

*Last Updated: January 2024*
