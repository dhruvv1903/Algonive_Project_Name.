package com.algonive.shift_manager.model;

import java.time.LocalDateTime;

public class Notification {

    private Long id;
    private String message;
    private LocalDateTime timestamp;

    public Notification() {}

    public Notification(Long id, String message) {
        this.id = id;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
