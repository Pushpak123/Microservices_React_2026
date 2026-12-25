package com.example.demo.controller;

import com.example.demo.publisher.RabbitMQProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
public class MessageController {

    private RabbitMQProducer rabbitMQProducer;

    public MessageController(RabbitMQProducer rabbitMQProducer) {
        this.rabbitMQProducer = rabbitMQProducer;
    }

    @GetMapping("publish")
    public ResponseEntity<String>sendMessage(@RequestParam("message") String message)
    {
        rabbitMQProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent to rabbitMQ ....");
    }
}
