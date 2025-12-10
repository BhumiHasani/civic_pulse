package com.civicpulse.service;

import com.civicpulse.model.Notification;
import com.civicpulse.model.User;
import com.civicpulse.repo.NotificationRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
public class NotificationService {
    private final NotificationRepository repo;
    public NotificationService(NotificationRepository repo){this.repo=repo;}
    public void notifyUser(User user, String title, String body){
        Notification n = new Notification();
        n.setUser(user);
        n.setTitle(title);
        n.setBody(body);
        n.setSentAt(Instant.now());
        n.setReadFlag(false);
        repo.save(n);
    }
}
