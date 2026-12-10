package com.example.recipient;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    private static final Logger log = LoggerFactory.getLogger(MessageController.class);
    private final MessageStore messageStore;

    public MessageController(MessageStore messageStore) {
        this.messageStore = messageStore;
    }

    @GetMapping("/message")
    public List<String> getMessages() {
        List<String> single = messageStore.pollOne();
        log.info("GET /message (v2 single-message) called — returning: {}", single);
        return single;
    }
}
