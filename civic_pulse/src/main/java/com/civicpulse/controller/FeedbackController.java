package com.civicpulse.controller;

import com.civicpulse.model.Complaint;
import com.civicpulse.model.Feedback;
import com.civicpulse.model.User;
import com.civicpulse.repo.FeedbackRepository;
import com.civicpulse.repo.ComplaintRepository;
import com.civicpulse.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    private final FeedbackRepository feedbackRepo;
    private final ComplaintRepository complaintRepo;
    private final UserRepository userRepo;

    public FeedbackController(FeedbackRepository feedbackRepo, ComplaintRepository complaintRepo, UserRepository userRepo) {
        this.feedbackRepo = feedbackRepo;
        this.complaintRepo = complaintRepo;
        this.userRepo = userRepo;
    }

    @PostMapping
    public ResponseEntity<?> submit(@RequestBody Map<String,Object> body, Authentication auth) {
        Long complaintId = Long.valueOf(body.get("complaintId").toString());
        int rating = Integer.parseInt(body.get("rating").toString());
        String comment = (String) body.getOrDefault("comment","");
        Complaint c = complaintRepo.findById(complaintId).orElseThrow();
        User u = userRepo.findByEmail(auth.getName()).orElseThrow();
        Feedback f = new Feedback();
        f.setComplaint(c); f.setUser(u); f.setRating(rating); f.setComment(comment); f.setCreatedAt(Instant.now());
        feedbackRepo.save(f);
        return ResponseEntity.ok(Map.of("message","Feedback saved"));
    }
}
