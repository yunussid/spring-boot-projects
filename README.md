# Spring Boot Projects

A collection of Spring Boot projects demonstrating various concepts and frameworks.

## Projects

### 1. firstSpringBootProject
Basic Spring Boot project with dependency injection, bean configuration, and component scanning examples.
- Technologies: Spring Boot, Lombok, JPA, MySQL
- Port: 8080 (default)

### 2. springboot-rest-api
Simple REST API project with basic Spring Boot setup.
- Technologies: Spring Boot, Web (MVC)
- Port: 8080

### 3. springboot-restful-webservices
A comprehensive RESTful web services project with:
- JPA and Hibernate ORM
- MySQL database integration
- ModelMapper for DTO mapping
- Validation annotations
- Spring Boot Actuator
- Technologies: Spring Boot, Web, JPA, MySQL, ModelMapper, Validation
- Port: 8080/8083 (configurable)

### 4. spring-boot-security-learn
Security learning project demonstrating Spring Security concepts.

## Setup Instructions

### Prerequisites
- Java 22 or higher
- Maven 3.9.x
- MySQL 8.0+

### Database Setup
Create a MySQL database for the springboot-restful-webservices project:
```sql
CREATE DATABASE user_management;
```

Update database credentials in `application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=your_password
```

### Build & Run

#### Build all projects
```bash
cd springProject
mvn -DskipTests clean package
```

#### Run a specific project
```bash
# springboot-restful-webservices example
cd springboot-restful-webservices
java -jar target/springboot-restful-webservices-0.0.1-SNAPSHOT.jar
```

Access the application at `http://localhost:8080/api/hello` (or configured port).

## Project Structure
```
springProject/
├── firstSpringBootProject/
├── springboot-rest-api/
├── springboot-restful-webservices/
├── spring-boot-security-learn/
├── .gitignore
└── README.md
```

## Notes
- Lombok annotation processing is configured via maven-compiler-plugin
- All projects use Spring Boot 4.0.1 with Java 22
- MySQL connector version 9.5.0
- ModelMapper 3.1.1 for DTO transformations

## License
Open source - use freely for learning and development.

