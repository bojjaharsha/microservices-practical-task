package com.example.collector;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CollectorScheduler {

    private static final Logger log = LoggerFactory.getLogger(CollectorScheduler.class);
    private final RecipientClient recipientClient;

    public CollectorScheduler(RecipientClient recipientClient) {
        this.recipientClient = recipientClient;
    }

    @Scheduled(fixedRateString = "${app.scheduler.interval-ms}")
    public void collectMessages() {
        log.info("Collector scheduler triggered — calling GET /message on micro-recipient");
        try {
            List<String> messages = recipientClient.getMessages();
            if (messages == null || messages.isEmpty()) {
                log.info("Collector received no new messages");
            } else {
                log.info("Collector received {} message(s): {}", messages.size(), messages);
            }
        } catch (Exception e) {
            log.error("Failed to fetch messages from micro-recipient: {}", e.getMessage());
        }
    }
}
