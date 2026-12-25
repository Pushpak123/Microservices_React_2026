package com.example.demo;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;


@OpenAPIDefinition(
        info = @Info(
                title = "Employee Service Rest APIS",
                description = "Employee Service Rest APIS Description",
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
                description = "Employee-Service Docs",
                url = "https://www.javaguides.net"


        )
)
@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient

public class EmployeeServiceApplication {

//    @Bean
//    public RestTemplate restTemplate()
//    {
//        return new RestTemplate();
//    }

    @Bean
    public WebClient webClient()
    {

        return WebClient.builder().build();
    }

	public static void main(String[] args) {

        SpringApplication.run(EmployeeServiceApplication.class, args);
        System.out.println("hello java world");
	}

}
