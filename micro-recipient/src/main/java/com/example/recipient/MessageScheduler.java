package com.example.recipient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MessageScheduler {

    private static final Logger log = LoggerFactory.getLogger(MessageScheduler.class);

    private final RabbitTemplate rabbitTemplate;
    private final MessageStore messageStore;
    private final String queueName;

    public MessageScheduler(
            RabbitTemplate rabbitTemplate,
            MessageStore messageStore,
            @Value("${app.rabbitmq.queue}") String queueName) {
        this.rabbitTemplate = rabbitTemplate;
        this.messageStore = messageStore;
        this.queueName = queueName;
    }

    @Scheduled(fixedRateString = "${app.scheduler.interval-ms}")
    public void pollMessages() {
        log.info("Recipient scheduler triggered — polling RabbitMQ queue '{}'", queueName);
        int count = 0;
        try {
            Object raw;
            while ((raw = rabbitTemplate.receiveAndConvert(queueName)) != null) {
                String message = raw.toString();
                messageStore.add(message);
                count++;
                log.info("Collected message from RabbitMQ: '{}'", message);
            }
            if (count == 0) {
                log.info("No new messages in RabbitMQ queue '{}'", queueName);
            }
        } catch (Exception e) {
            log.error("Failed to poll RabbitMQ queue '{}': {}", queueName, e.getMessage());
        }
    }
}
