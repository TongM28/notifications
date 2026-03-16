package com.example.notificationemailhost.consumer;

import com.example.notificationemailhost.dto.NotificationRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    @KafkaListener(topics = "email_jobs", groupId = "email-consumer-group")
    public void consume(NotificationRequest request) {
        System.out.println("[EMAIL-HOST] Received EMAIL job: " + request.toString());
    }
}
