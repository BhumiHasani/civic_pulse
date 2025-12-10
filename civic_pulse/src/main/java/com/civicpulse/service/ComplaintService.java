package com.civicpulse.service;

import com.civicpulse.model.Complaint;
import com.civicpulse.model.User;
import com.civicpulse.repo.ComplaintRepository;
import com.civicpulse.repo.UserRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintService {
    private final ComplaintRepository repo;
    private final UserRepository userRepo;
    public ComplaintService(ComplaintRepository repo, UserRepository userRepo) {
        this.repo = repo; this.userRepo = userRepo;
    }

    public Complaint save(Complaint c) {
        if (c.getCreatedAt()==null) c.setCreatedAt(Instant.now());
        return repo.save(c);
    }

    public List<Complaint> byUser(User u){ return repo.findByUser(u); }

    public Complaint assignOfficer(Long complaintId, Long officerId, Complaint.Priority priority, LocalDateTime deadline){
        Complaint c = repo.findById(complaintId).orElseThrow();
        User o = userRepo.findById(officerId).orElseThrow();
        c.setAssignedOfficer(o);
        c.setPriority(priority);
        c.setResolutionDeadline(deadline);
        c.setStatus("In Progress");
        return repo.save(c);
    }

    public Complaint resolveComplaint(Long complaintId, String notes, String imagePath){
        Complaint c = repo.findById(complaintId).orElseThrow();
        c.setResolutionNotes(notes);
        c.setResolutionImagePath(imagePath);
        c.setStatus("Resolved");
        return repo.save(c);
    }

    public List<Complaint> all(){ return repo.findAll(); }
}
