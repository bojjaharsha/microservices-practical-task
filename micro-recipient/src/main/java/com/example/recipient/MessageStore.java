package com.example.recipient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.springframework.stereotype.Component;

@Component
public class MessageStore {

    private final ConcurrentLinkedQueue<String> messages = new ConcurrentLinkedQueue<>();

    public void add(String message) {
        messages.add(message);
    }

    public List<String> drainAll() {
        List<String> result = new ArrayList<>();
        String msg;
        while ((msg = messages.poll()) != null) {
            result.add(msg);
        }
        return result;
    }
}
