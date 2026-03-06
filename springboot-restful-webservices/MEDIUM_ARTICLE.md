# How to Deploy Spring Boot + MySQL Using Docker (Step-by-Step Guide)

In this article, I'll show you how to deploy a Spring Boot application with MySQL database using Docker containers connected via a network bridge.

---

## What You'll Learn

- Docker basics and important flags
- Creating Docker networks for container communication
- Running MySQL in a Docker container
- Dockerizing a Spring Boot application
- Connecting both containers using a bridge network
- Using Spring Profiles for different environments

---

## Docker Flags You Need to Know

| Flag | Description |
|------|-------------|
| `-d` | Run container in detached mode (background) |
| `-t` | Tag the image with a name |
| `-p` | Map host port to container port |
| `-e` | Set environment variable |
| `-it` | Interactive terminal (for exec commands) |
| `--name` | Assign a name to the container |
| `--network` | Connect container to a network |

---

## Step 1: Create a Docker Network

First, we need to create a bridge network so both containers can communicate with each other.

```bash
docker network create springboot-mysql-network
```

Verify the network was created:

```bash
docker network ls
```

---

## Step 2: Run MySQL Container

Pull the MySQL image:

```bash
docker pull mysql:8.0
```

Check the image is downloaded:

```bash
docker images
```

Run the MySQL container:

```bash
docker run -d \
  --name mysql-container \
  --network springboot-mysql-network \
  -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=user_management \
  -e MYSQL_USER=admin \
  -e MYSQL_PASSWORD=admin123 \
  mysql:8.0
```

Verify MySQL is running:

```bash
docker ps
```

View MySQL logs:

```bash
docker logs -f mysql-container
```

---

## Step 3: Connect to MySQL (Optional)

To connect to the MySQL shell inside the container:

```bash
docker exec -it mysql-container mysql -u root -p
```

Enter password: `root`

### Useful MySQL Commands

```sql
SHOW DATABASES;
USE user_management;
SHOW TABLES;
SELECT * FROM users;
EXIT;
```

---

## Step 4: Create Dockerfile for Spring Boot

Create a `Dockerfile` in your project root:

```dockerfile
FROM eclipse-temurin:22

LABEL maintainer="your-email@gmail.com"

WORKDIR /app

COPY target/springboot-restful-webservices-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## Step 5: Build and Run Spring Boot Container

Build the JAR file:

```bash
mvn clean package -DskipTests
```

Build the Docker image:

```bash
docker build -t springboot-restful-webservices .
```

Verify the image:

```bash
docker images
```

Run the Spring Boot container:

```bash
docker run -d \
  --name springboot-restful-app \
  --network springboot-mysql-network \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql-container:3306/user_management \
  -e SPRING_DATASOURCE_USERNAME=admin \
  -e SPRING_DATASOURCE_PASSWORD=admin123 \
  -e SPRING_JPA_HIBERNATE_DDL_AUTO=update \
  springboot-restful-webservices
```

Check the container is running:

```bash
docker ps
```

View application logs:

```bash
docker logs -f springboot-restful-app
```

---

## How the Connection Works

```
┌─────────────────┐                              ┌─────────────────┐
│  Spring Boot    │◄────── Bridge Network ──────►│     MySQL       │
│  (Port 8080)    │    springboot-mysql-network  │   (Port 3306)   │
└─────────────────┘                              └─────────────────┘
```

Both containers are on the same network, so Spring Boot can connect to MySQL using the container name `mysql-container` as the hostname.

---

## Using Docker Compose (Recommended)

Create a `docker-compose.yml` file:

```yaml
version: '3.8'

services:
  mysql-container:
    image: mysql:8.0
    container_name: mysql-container
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: user_management
      MYSQL_USER: admin
      MYSQL_PASSWORD: admin123
    ports:
      - "3306:3306"
    networks:
      - springboot-mysql-network

  springboot-app:
    build: .
    container_name: springboot-restful-app
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql-container:3306/user_management
      SPRING_DATASOURCE_USERNAME: admin
      SPRING_DATASOURCE_PASSWORD: admin123
      SPRING_JPA_HIBERNATE_DDL_AUTO: update
    depends_on:
      - mysql-container
    networks:
      - springboot-mysql-network

networks:
  springboot-mysql-network:
    driver: bridge
```

Run with Docker Compose:

```bash
mvn clean package -DskipTests
docker-compose up -d --build
docker-compose ps
docker-compose logs -f
```

Stop containers:

```bash
docker-compose down
```

---

## Using Spring Profiles for Different Environments

### application.properties

```properties
spring.application.name=springboot-restful-webservices
spring.profiles.active=dev
```

### application-dev.properties (Local Development)

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/user_management
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

### application-docker.properties (Docker Environment)

```properties
spring.datasource.url=jdbc:mysql://mysql-container:3306/user_management
spring.datasource.username=admin
spring.datasource.password=admin123
spring.jpa.hibernate.ddl-auto=update
```

### application-prod.properties (Production)

```properties
spring.datasource.url=jdbc:mysql://${DB_HOST}:3306/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=none
```

### Running with Profiles

Local:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Docker:
```bash
docker run -d --name springboot-restful-app \
  --network springboot-mysql-network \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=docker \
  springboot-restful-webservices
```

Production:
```bash
docker run -d --name springboot-restful-app \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_HOST=prod-mysql-server \
  -e DB_NAME=user_management \
  -e DB_USER=produser \
  -e DB_PASSWORD=prodpass123 \
  springboot-restful-webservices
```

---

## Push to Docker Hub

```bash
docker login
docker tag springboot-restful-webservices <your-username>/springboot-restful-webservices
docker push <your-username>/springboot-restful-webservices
```

---

## Clean Up

```bash
docker stop springboot-restful-app mysql-container
docker rm springboot-restful-app mysql-container
docker rmi springboot-restful-webservices mysql:8.0
docker network rm springboot-mysql-network
```

---

## Summary

| Profile | Database Host | Use Case |
|---------|---------------|----------|
| `dev` | localhost:3306 | Local development |
| `docker` | mysql-container:3306 | Docker environment |
| `prod` | ${DB_HOST}:3306 | Production |

---

## Key Takeaways

1. Use Docker networks to connect containers
2. Reference containers by name (not IP) when on the same network
3. Use Spring Profiles for different environments
4. Docker Compose simplifies multi-container deployments

---

*Happy Coding! 🚀*
