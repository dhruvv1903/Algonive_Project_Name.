package com.algonive.shift_manager.controller;

import com.algonive.shift_manager.model.Notification;
import com.algonive.shift_manager.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // Get all notifications
    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications() {
        return ResponseEntity.ok(notificationService.getAllNotifications());
    }

    // Clear all notifications
    @DeleteMapping("/clear")
    public ResponseEntity<String> clearNotifications() {
        notificationService.clearNotifications();
        return ResponseEntity.ok("All notifications cleared successfully.");
    }
}
