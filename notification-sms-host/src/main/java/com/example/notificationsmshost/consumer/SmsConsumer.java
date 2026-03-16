package com.example.notificationsmshost.consumer;

import com.example.notificationsmshost.dto.NotificationRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class SmsConsumer {

    @KafkaListener(topics = "sms_jobs", groupId = "sms-consumer-group")
    public void consume(NotificationRequest request) {
        System.out.println("[SMS-HOST] Received SMS job: " + request.toString());
    }
}
