package com.example.sender;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class CustomMetricsService {

    private static final Logger log = LoggerFactory.getLogger(CustomMetricsService.class);

    private final AtomicInteger randomGaugeValue = new AtomicInteger(0);
    private final Counter notificationsSentCounter;

    public CustomMetricsService(MeterRegistry meterRegistry) {
        meterRegistry.gauge("custom_random_metric", randomGaugeValue);
        this.notificationsSentCounter = Counter.builder("notifications_sent_total")
                .description("Total number of notifications sent via POST /notification")
                .register(meterRegistry);
    }

    @Scheduled(fixedRate = 5000)
    public void updateRandomMetric() {
        int value = ThreadLocalRandom.current().nextInt(1, 101);
        randomGaugeValue.set(value);
        log.debug("Updated custom_random_metric to {}", value);
    }

    public void incrementNotificationsSent() {
        notificationsSentCounter.increment();
    }
}
