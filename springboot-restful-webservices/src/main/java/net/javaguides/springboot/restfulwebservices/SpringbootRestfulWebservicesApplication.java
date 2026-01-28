package net.javaguides.springboot.restfulwebservices;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot REST API Documentation",
                version = "1.0",
                contact = @Contact(
                        name = "Yunus Iqbal Siddique",
                        email = "yunussiddiqui55@gmail.com",
                        url = "https://www.javaguides.net"),
                license = @License(
                        name="Apache 2.0",
                        url="http://www.apache.org/licenses/LICENSE-2.0.html"
                ),
                description = "Documentation for Spring Boot RESTful Web Services"
        ),
        externalDocs = @ExternalDocumentation(
                description = "Spring Boot RESTful Web Services Documentation",
                url = "https://www.javaguides.net/p/spring-boot-rest-api-documentation.html"
        )
)
public class SpringbootRestfulWebservicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootRestfulWebservicesApplication.class, args);
    }
}

