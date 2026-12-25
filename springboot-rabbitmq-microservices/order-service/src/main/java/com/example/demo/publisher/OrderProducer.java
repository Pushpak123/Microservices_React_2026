package com.example.demo.publisher;

import com.example.demo.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
    private static final Logger LOGGER= LoggerFactory.getLogger(OrderProducer.class);
    private RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.binding.routing.key}")
    private String orderRoutingKey;

    @Value("${rabbitmq.binding.email.routing.key}")
    private String emailRoutingKey;

    public void sendMessage(OrderEvent orderEvent)
    {
        LOGGER.info(String.format("Order Event sent to the rabbitmq => %s",orderEvent.toString()));
        rabbitTemplate.convertAndSend(exchange,orderRoutingKey,orderEvent);
        rabbitTemplate.convertAndSend(exchange,emailRoutingKey,orderEvent);
    }
}
