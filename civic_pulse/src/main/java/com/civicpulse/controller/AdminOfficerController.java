package com.civicpulse.controller;

import com.civicpulse.dto.AdminDtos;
import com.civicpulse.model.Complaint;
import com.civicpulse.model.User;
import com.civicpulse.repo.ComplaintRepository;
import com.civicpulse.repo.UserRepository;
import com.civicpulse.service.ComplaintService;
import com.civicpulse.service.FileStorageService;
import com.civicpulse.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminOfficerController {

    private final ComplaintRepository complaints;
    private final ComplaintService complaintService;
    private final UserRepository userRepo;
    private final FileStorageService fileStorageService;
    private final NotificationService notificationService;

    public AdminOfficerController(ComplaintRepository complaints,
                                  ComplaintService complaintService,
                                  UserRepository userRepo,
                                  FileStorageService fileStorageService,
                                  NotificationService notificationService) {
        this.complaints = complaints;
        this.complaintService = complaintService;
        this.userRepo = userRepo;
        this.fileStorageService = fileStorageService;
        this.notificationService = notificationService;
    }

    // ======================================================
    // 1) Get all complaints (Admin only)
    // ======================================================
    @GetMapping("/complaints")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Complaint>> all(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status) {

        List<Complaint> list;

        if (category != null && status != null) {
            list = complaints.findAll().stream()
                    .filter(c -> category.equalsIgnoreCase(c.getCategory()) &&
                            status.equalsIgnoreCase(c.getStatus()))
                    .toList();
        } else if (category != null) {
            list = complaints.findAll().stream()
                    .filter(c -> category.equalsIgnoreCase(c.getCategory()))
                    .toList();
        } else if (status != null) {
            list = complaints.findAll().stream()
                    .filter(c -> status.equalsIgnoreCase(c.getStatus()))
                    .toList();
        } else {
            list = complaints.findAll();
        }

        return ResponseEntity.ok(list);
    }

    // ======================================================
    // 2) Assign officer to complaint (Admin only)
    // ======================================================
    @PutMapping("/complaints/{id}/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assign(@PathVariable Long id,
                                    @RequestBody AdminDtos.AssignRequest req) {

        Complaint.Priority p = Complaint.Priority.valueOf(req.priority());

        Complaint updated = complaintService.assignOfficer(
                id,
                req.officerId(),
                p,
                req.resolutionDeadline()
        );

        User officer = userRepo.findById(req.officerId()).orElseThrow();
        notificationService.notifyUser(
                officer,
                "New Complaint Assigned",
                "Complaint #" + id + " has been assigned to you."
        );

        return ResponseEntity.ok(Map.of("message", "Assigned", "complaint", updated));
    }

    // ======================================================
    // 3) Resolve complaint (Officer/Admin)
    // ======================================================
    @PostMapping("/complaints/{id}/resolve")
    @PreAuthorize("hasAnyRole('OFFICER','ADMIN')")
    public ResponseEntity<?> resolve(@PathVariable Long id,
                                     @RequestParam String notes,
                                     @RequestParam(required = false) MultipartFile image)
            throws IOException {

        String path = null;

        if (image != null && !image.isEmpty()) {
            path = fileStorageService.store(image);
        }

        Complaint c = complaintService.resolveComplaint(id, notes, path);

        return ResponseEntity.ok(Map.of("message", "Resolved", "complaint", c));
    }

}
