# springboot-restful-webservices

Minimal Spring Boot RESTful project skeleton with Web + JPA + MySQL dependencies.

Build & run

```bash
cd springboot-restful-webservices
mvn -DskipTests package
java -jar target/springboot-restful-webservices-0.0.1-SNAPSHOT.jar
```

Notes
- Update `src/main/resources/application.properties` with your MySQL credentials and database name.
- Java 22 is used to match the environment; change `<java.version>` in `pom.xml` if needed.

