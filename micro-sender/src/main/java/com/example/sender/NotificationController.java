package com.example.sender;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    private final RabbitTemplate rabbitTemplate;
    private final CustomMetricsService customMetricsService;
    private final String queueName;

    public NotificationController(
            RabbitTemplate rabbitTemplate,
            CustomMetricsService customMetricsService,
            @Value("${app.rabbitmq.queue}") String queueName) {
        this.rabbitTemplate = rabbitTemplate;
        this.customMetricsService = customMetricsService;
        this.queueName = queueName;
    }

    @PostMapping("/notification")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
        log.info("POST /notification received from user='{}' with message='{}'",
                request.user(), request.message());
        rabbitTemplate.convertAndSend(queueName, request.message());
        customMetricsService.incrementNotificationsSent();
        log.info("Message added to RabbitMQ queue '{}': '{}'", queueName, request.message());
        return ResponseEntity.ok("Notification queued successfully");
    }
}
