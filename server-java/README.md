# Chat App Java Spring Boot Backend

This directory contains the complete Spring Boot rewrite of the Chat App backend, replacing the Express and TypeScript `server` application.

## Technologies Used

- **Java 21**
- **Spring Boot 3.2.4**: Web, Data JPA, Data MongoDB, Data Redis, Security, WebSocket
- **Databases**:
  - PostgreSQL (for Users, Conversations, Memberships, Blocked users)
  - MongoDB (for raw chat Message documents, just like the Node version)
  - Redis (caching and rate limiting ready config)

## Application Architecture Parity

We carefully preserved the complex database models of the Node backend:

- `com.chatapp.server.entity.pg.User` -> PostgreSQL user model
- `com.chatapp.server.entity.pg.Conversation` -> PostgreSQL conversation tracking
- `com.chatapp.server.entity.mongo.Message` -> MongoDB document for Messages, maintaining the sequence number pattern, delivery status mapping, Reactions array, and full-text indexing mechanisms exactly like the Mongoose model in the original `server`.

Controllers have been structured in `src/main/java/com/chatapp/server/controller/`:

- `AuthController`: User registration & login with password hashing.
- `MessageController`: Pagination with MongoDB.

WebSocket has been configured natively using Spring Boot STOMP/SockJS rather than socket.io in `WebSocketConfig.java`.

## Setup Instructions

1. Ensure you have Java 21+ and Maven installed.
2. In this directory (`server-java`), verify your database credentials inside `src/main/resources/application.yml`. Or provide env variables matching what you had:
   ```bash
   export DATABASE_URL="jdbc:postgresql://localhost:5432/chatapp"
   export MONGO_URI="mongodb://localhost:27017/chatapp"
   ```
3. Boot the application:
   ```bash
   mvn spring-boot:run
   ```

To package it into a deployable JAR:

```bash
mvn clean package
java -jar target/server-0.0.1-SNAPSHOT.jar
```
