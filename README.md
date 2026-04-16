# 🚀 Microservices Project (Spring Boot + Docker)

## 📌 Overview

This project demonstrates a **Microservices Architecture** built using Spring Boot.
It includes multiple services communicating asynchronously using RabbitMQ, with Redis caching and MySQL persistence.

---

## 🧩 Services

### 🔹 User Service

* Handles user creation and retrieval
* Uses **MySQL** for persistence
* Uses **Redis** for caching (performance optimization)
* Sends messages to RabbitMQ for email processing

### 🔹 Email Service

* Consumes messages from RabbitMQ
* Sends emails to users asynchronously

---

## ⚙️ Tech Stack

* ☕ Spring Boot
* 🐳 Docker & Docker Compose
* 🐬 MySQL
* ⚡ Redis (Caching)
* 🐰 RabbitMQ (Message Broker)

---

## 🏗️ Architecture

```
Client
   ↓
User Service
   ↓
Redis (Cache)
   ↓ (Miss)
MySQL (DB)
   ↓
RabbitMQ  →  Email Service → Email Sent
```

---

## 🔄 Flow Explanation

1. User sends request to create/fetch user
2. Service checks Redis (cache)
3. If cache miss → fetch from MySQL
4. Store result in Redis (with TTL)
5. Send message to RabbitMQ
6. Email Service consumes and sends email

---

## 🐳 How to Run

### Step 1: Build Services

```bash
mvn clean package -DskipTests
```

### Step 2: Run with Docker

```bash
docker compose up --build
```

---

## 🌐 Endpoints

### User Service

```
POST /user/register
GET /redis/user/{id}
```

---

## 📊 Features

✔ Microservices architecture
✔ Asynchronous communication
✔ Redis caching (Cache Hit/Miss)
✔ Dockerized setup
✔ Scalable design

---

## 🔥 Future Improvements

* API Gateway (Spring Cloud Gateway)
* Service Discovery (Eureka)
* JWT Authentication
* Circuit Breaker (Resilience4j)

---

## 👨‍💻 Author

**Himanshu Sharma**

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
