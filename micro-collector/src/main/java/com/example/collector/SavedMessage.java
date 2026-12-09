package com.example.collector;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "saved_messages")
public class SavedMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String message;

    @Column(name = "received_at", nullable = false)
    private Instant receivedAt;

    protected SavedMessage() {}

    public SavedMessage(String message, Instant receivedAt) {
        this.message = message;
        this.receivedAt = receivedAt;
    }

    public Long getId() { return id; }
    public String getMessage() { return message; }
    public Instant getReceivedAt() { return receivedAt; }
}
