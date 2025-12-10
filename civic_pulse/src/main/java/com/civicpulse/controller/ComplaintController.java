package com.civicpulse.controller;

import com.civicpulse.model.Complaint;
import com.civicpulse.model.User;
import com.civicpulse.repo.UserRepository;
import com.civicpulse.service.ComplaintService;
import com.civicpulse.service.FileStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {
    private final ComplaintService complaints;
    private final FileStorageService storage;
    private final UserRepository users;

    public ComplaintController(ComplaintService complaints, FileStorageService storage, UserRepository users) {
        this.complaints = complaints; this.storage = storage; this.users = users;
    }

    @PostMapping
    public ResponseEntity<?> create(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String category,
            @RequestParam String location,
            @RequestParam(required=false) String zone,
            @RequestParam(required=false) MultipartFile image,
            Authentication authentication) throws IOException {

        String email = authentication.getName();
        User u = users.findByEmail(email).orElseThrow();
        String path = storage.store(image);

        Complaint c = new Complaint();
        c.setTitle(title); c.setDescription(description); c.setCategory(category);
        c.setLocation(location); c.setZone(zone); c.setImagePath(path); c.setStatus("Pending");
        c.setUser(u);

        Complaint saved = complaints.save(c);
        return ResponseEntity.ok(Map.of("id", saved.getId(), "status", saved.getStatus()));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<Complaint>> myComplaints(@PathVariable Long id, Authentication auth) {
        User reqUser = users.findById(id).orElseThrow();
        User current = users.findByEmail(auth.getName()).orElseThrow();
        boolean allowed = current.getId().equals(id) || current.getRole().name().matches("ADMIN|OFFICER");
        if (!allowed) return ResponseEntity.status(403).build();
        return ResponseEntity.ok(complaints.byUser(reqUser));
    }
}
