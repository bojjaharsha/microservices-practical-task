package com.example.recipient;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.springframework.stereotype.Component;

@Component
public class MessageStore {

    private final ConcurrentLinkedQueue<String> messages = new ConcurrentLinkedQueue<>();

    public void add(String message) {
        messages.add(message);
    }

    public List<String> pollOne() {
        String msg = messages.poll();
        return msg != null ? List.of(msg) : List.of();
    }
}
