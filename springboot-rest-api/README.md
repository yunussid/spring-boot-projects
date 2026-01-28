# springboot-rest-api

A minimal Spring Boot REST API sample project.

Quick start

1. Build:

```bash
cd springboot-rest-api
./mvnw -DskipTests package
```

2. Run (jar):

```bash
java -jar target/springboot-rest-api-0.0.1-SNAPSHOT.jar
```

3. Test endpoint:

```bash
curl http://localhost:8080/api/hello
# -> Hello from springboot-rest-api
```

Notes
- Uses Spring Boot 4.0.1 and Java 25 by default to match your environment.

