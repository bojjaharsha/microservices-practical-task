package com.example.collector;

import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CollectorScheduler {

    private static final Logger log = LoggerFactory.getLogger(CollectorScheduler.class);
    private final RecipientClient recipientClient;
    private final SavedMessageRepository repository;

    public CollectorScheduler(RecipientClient recipientClient, SavedMessageRepository repository) {
        this.recipientClient = recipientClient;
        this.repository = repository;
    }

    @Scheduled(fixedRateString = "${app.scheduler.interval-ms}")
    public void collectMessages() {
        log.info("Collector v2 scheduler triggered — calling GET /message on micro-recipient");
        try {
            List<String> messages = recipientClient.getMessages();
            if (messages == null || messages.isEmpty()) {
                log.info("Collector v2 received no new messages");
                return;
            }
            for (String msg : messages) {
                SavedMessage saved = repository.save(new SavedMessage(msg, Instant.now()));
                log.info("Saved message to Postgres with id={}: '{}'", saved.getId(), saved.getMessage());
            }
        } catch (Exception e) {
            log.error("Failed to fetch or save messages: {}", e.getMessage());
        }
    }
}
