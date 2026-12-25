package com.example.demo.spring_profiles_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringProfilesDemoApplication {

	public static void main(String[] args) {

        SpringApplication.run(SpringProfilesDemoApplication.class, args);
        System.out.println("hello java world");
	}

}
