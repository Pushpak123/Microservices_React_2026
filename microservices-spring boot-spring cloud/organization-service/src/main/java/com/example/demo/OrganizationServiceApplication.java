package com.example.demo;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@OpenAPIDefinition(
        info = @Info(
                title = "Organization Service Rest APIS",
                description = "Organization Service Rest APIS Description",
                version = "v1.0",
                contact = @Contact(
                        name = "Ramesh",
                        email = "javaguides.net@gmail,com",
                        url = "https://www.javaguides.net"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.javaguides.net"

                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Organization-Service Docs",
                url = "https://www.javaguides.net"


        )
)
@SpringBootApplication
@EnableDiscoveryClient
public class OrganizationServiceApplication {

	public static void main(String[] args) {

        SpringApplication.run(OrganizationServiceApplication.class, args);
        System.out.println("hello java world");
	}

}
