package com.example.visualizer;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VisualizerController {

    private static final Logger log = LoggerFactory.getLogger(VisualizerController.class);
    private final SavedMessageRepository repository;

    public VisualizerController(SavedMessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/saved-messages")
    public List<SavedMessage> getSavedMessages() {
        List<SavedMessage> messages = repository.findAll();
        log.info("GET /saved-messages called — returning {} saved message(s)", messages.size());
        return messages;
    }
}
