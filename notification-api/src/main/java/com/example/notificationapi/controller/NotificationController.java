package com.example.notificationapi.controller;

import com.example.notificationapi.dto.Channel;
import com.example.notificationapi.dto.NotificationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final KafkaTemplate<String, NotificationRequest> kafkaTemplate;

    public NotificationController(KafkaTemplate<String, NotificationRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public ResponseEntity<Void> sendNotification(@RequestBody NotificationRequest request) {
        String topic = request.getChannel() == Channel.SMS ? "sms_jobs" : "email_jobs";
        kafkaTemplate.send(topic, request);
        return ResponseEntity.accepted().build();
    }
}
