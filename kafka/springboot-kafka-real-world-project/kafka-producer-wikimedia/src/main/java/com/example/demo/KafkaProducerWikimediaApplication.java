package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaProducerWikimediaApplication implements CommandLineRunner {

    @Autowired
    private WikimediaChangesProducer wikimediaChangesProducer;


    public static void main(String[] args) {

        SpringApplication.run(KafkaProducerWikimediaApplication.class, args);
        System.out.println("hello java world");
    }

    @Override
    public void run(String... args) throws Exception {
        wikimediaChangesProducer.sendMessage();

    }

}
