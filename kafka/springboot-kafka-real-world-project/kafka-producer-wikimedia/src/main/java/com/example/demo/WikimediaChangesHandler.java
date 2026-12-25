package com.example.demo;

import com.launchdarkly.eventsource.EventHandler;
import com.launchdarkly.eventsource.MessageEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;


public class WikimediaChangesHandler implements EventHandler {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(WikimediaChangesHandler.class);


    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String topic;


    public WikimediaChangesHandler(
            KafkaTemplate<String, String> kafkaTemplate,
            String topic) {

        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }


    @Override
    public void onOpen() {
        LOGGER.info("Wikimedia connection opened");
    }


    @Override
    public void onClosed() {
        LOGGER.info("Wikimedia connection closed");
    }


    @Override
    public void onMessage(
            String event,
            MessageEvent messageEvent) {

        LOGGER.info("Event data -> {}", messageEvent.getData());

        kafkaTemplate.send(
                topic,
                messageEvent.getData()
        );
    }


    @Override
    public void onComment(String comment) {
    }


    @Override
    public void onError(Throwable throwable) {

        LOGGER.error(
                "Wikimedia connection error",
                throwable
        );
    }
}