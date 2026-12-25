package com.example.demo;

import com.launchdarkly.eventsource.EventHandler;
import com.launchdarkly.eventsource.EventSource;
import okhttp3.Headers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Service
public class WikimediaChangesProducer {

    @Value("${spring.kafka.topic.name}")
    private String topicName;

    private final KafkaTemplate<String, String> kafkaTemplate;


    public WikimediaChangesProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void sendMessage() throws InterruptedException {

        EventHandler eventHandler =
                new WikimediaChangesHandler(kafkaTemplate, topicName);


        String url =
                "https://stream.wikimedia.org/v2/stream/recentchange";


        Headers headers = new Headers.Builder()
                .add(
                        "User-Agent",
                        "WikimediaKafkaProducer/1.0 (contact: your-email@example.com)"
                )
                .add(
                        "Accept",
                        "text/event-stream"
                )
                .build();


        EventSource eventSource =
                new EventSource.Builder(
                        eventHandler,
                        URI.create(url)
                )
                        .headers(headers)
                        .reconnectTime(Duration.ofSeconds(5))
                        .build();


        eventSource.start();


        try {
            TimeUnit.MINUTES.sleep(10);
        }
        finally {
            eventSource.close();
        }
    }
}