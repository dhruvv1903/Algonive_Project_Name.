package com.algonive.shift_manager.service;

import com.algonive.shift_manager.model.Notification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public Notification addNotification(String message) {
        Notification notification = new Notification(counter.getAndIncrement(), message);
        notifications.add(notification);
        return notification;
    }

    public List<Notification> getAllNotifications() {
        return Collections.unmodifiableList(notifications);
    }

    public void clearNotifications() {
        notifications.clear();
    }
}
