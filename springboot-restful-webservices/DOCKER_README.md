# Docker Deployment: Spring Boot + MySQL (Network Bridge)

## Docker Flags Explained

```
-d           # Run container in detached mode (background)
-t           # Tag the image with a name
-p           # Map host port to container port
-e           # Set environment variable
-it          # Interactive terminal (for exec commands)
--name       # Assign a name to the container
--network    # Connect container to a network
```

## Step 0: Create Docker Network

```
Step 1: docker network create springboot-mysql-network   # Create a bridge network

Step 2: docker network ls                                # List all networks
```

## Server 1: MySQL Container

```
Step 1: docker pull mysql:8.0                  # Pull MySQL image

Step 2: docker images                          # List all images

Step 3: docker run -d --name mysql-container --network springboot-mysql-network -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=user_management -e MYSQL_USER=admin -e MYSQL_PASSWORD=admin123 mysql:8.0   # Run MySQL container

Step 4: docker ps                              # Check MySQL is running

Step 5: docker logs -f mysql-container         # View MySQL logs

Step 6: docker exec -it mysql-container mysql -u root -p   # Connect to MySQL (password: root)
```

## MySQL Credentials

```
Root User: root
Root Password: root
Database: user_management
App User: admin
App Password: admin123
```

## MySQL Commands (Inside MySQL Shell)

```
SHOW DATABASES;                    # List all databases
USE user_management;               # Switch to database
SHOW TABLES;                       # List all tables
SELECT * FROM users;               # View users table
EXIT;                              # Exit MySQL shell
```

## Server 2: Spring Boot Application Container

```
Step 1: mvn clean package -DskipTests          # Build the JAR file

Step 2: docker build -t springboot-restful-webservices .   # Create Docker image

Step 3: docker images                          # List all images

Step 4: docker run -d --name springboot-restful-app --network springboot-mysql-network -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql-container:3306/user_management -e SPRING_DATASOURCE_USERNAME=admin -e SPRING_DATASOURCE_PASSWORD=admin123 -e SPRING_JPA_HIBERNATE_DDL_AUTO=update springboot-restful-webservices   # Run Spring Boot container

Step 5: docker ps                              # Check container is running

Step 6: docker logs -f springboot-restful-app  # View application logs
```

## Connection Flow (Network Bridge)

```
[Spring Boot App]  <------>  [springboot-mysql-network]  <------>  [MySQL Container]
   (Port 8080)                    (Bridge Network)                    (Port 3306)
```

## Docker Network Commands

```
docker network create springboot-mysql-network    # Create network
docker network ls                                 # List all networks
docker network inspect springboot-mysql-network   # View network details
docker network rm springboot-mysql-network        # Remove network
```

## Using Docker Compose (Recommended)

```
Step 1: mvn clean package -DskipTests    # Build JAR file

Step 2: docker-compose up -d --build     # Build and start all containers

Step 3: docker-compose ps                # Check running containers

Step 4: docker-compose logs -f           # View all logs

Step 5: docker-compose down              # Stop and remove containers
```

## Push to Docker Hub

```
Step 1: docker login                     # Login to Docker Hub

Step 2: docker tag springboot-restful-webservices <dockerhub_username>/springboot-restful-webservices   # Tag image

Step 3: docker push <dockerhub_username>/springboot-restful-webservices   # Push to Docker Hub

Step 4: docker pull <dockerhub_username>/springboot-restful-webservices   # Pull from Docker Hub
```

## Stop and Clean Up

```
docker stop springboot-restful-app mysql-container   # Stop containers
docker rm springboot-restful-app mysql-container     # Remove containers
docker rmi springboot-restful-webservices mysql:8.0  # Remove images
docker network rm springboot-mysql-network           # Remove network
docker volume rm mysql-data                          # Remove volume
```

## Important Notes

```
1. Both containers must be on same network (springboot-mysql-network) to communicate
2. Use container name (mysql-container) as hostname instead of IP
3. MySQL container must be running before Spring Boot container starts
4. Data is persisted in mysql-data volume
5. Ensure ports 3306 and 8080 are not in use
```

## Using Spring Profiles for Database

### application.properties (Default)

```
spring.application.name=springboot-restful-webservices
spring.profiles.active=dev
```

### application-dev.properties (Development - Local)

```
spring.datasource.url=jdbc:mysql://localhost:3306/user_management
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

### application-docker.properties (Docker Environment)

```
spring.datasource.url=jdbc:mysql://mysql-container:3306/user_management
spring.datasource.username=admin
spring.datasource.password=admin123
spring.jpa.hibernate.ddl-auto=update
```

### application-prod.properties (Production)

```
spring.datasource.url=jdbc:mysql://${DB_HOST}:3306/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=none
```

## Running with Profiles

### Local Development

```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Docker with Profile

```
docker run -d --name springboot-restful-app --network springboot-mysql-network -p 8080:8080 -e SPRING_PROFILES_ACTIVE=docker springboot-restful-webservices
```

### Docker Compose with Profile

```yaml
environment:
  SPRING_PROFILES_ACTIVE: docker
```

### Production with Environment Variables

```
docker run -d --name springboot-restful-app -p 8080:8080 -e SPRING_PROFILES_ACTIVE=prod -e DB_HOST=prod-mysql-server -e DB_NAME=user_management -e DB_USER=produser -e DB_PASSWORD=prodpass123 springboot-restful-webservices
```

## Profile Summary

```
dev      # Local development (localhost MySQL)
docker   # Docker environment (mysql-container hostname)
prod     # Production (uses environment variables)
```

