package com.example.demo;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot Rest API Documentation",
                description = "Spring Boot Rest API Documentation",
                version = "v1.0",
                contact = @Contact(
                        name = "Ramesh",
                        email = "avaguides.net@gmail.com" ,
                        url = "https://www.javaguides.net/"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.javaguides.net/licence"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Spring Boot User Management Documentation",
                url="https://www.javaguides.net/User-Management.html"
        )
)
public class SpringbootRestfulWebservicesApplication {

	public static void main(String[] args) {

        SpringApplication.run(SpringbootRestfulWebservicesApplication.class, args);
        System.out.println("hello java world");
	}

}
