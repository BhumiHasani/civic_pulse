package com.civicpulse.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
public class Complaint {
    public enum Priority { LOW, MEDIUM, HIGH }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length=2000)
    private String description;

    private String category;
    private String location;
    private String zone;
    private String imagePath;
    private String status;

    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_officer_id")
    private User assignedOfficer;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private LocalDateTime resolutionDeadline;

    @Column(length=2000)
    private String resolutionNotes;

    private String resolutionImagePath;

    private Integer reopenedCount;

    // getters/setters (only key ones shown, add rest)
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public String getCategory(){return category;}
    public void setCategory(String category){this.category=category;}
    public String getLocation(){return location;}
    public void setLocation(String location){this.location=location;}
    public String getZone(){return zone;}
    public void setZone(String zone){this.zone=zone;}
    public String getImagePath(){return imagePath;}
    public void setImagePath(String imagePath){this.imagePath=imagePath;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    public Instant getCreatedAt(){return createdAt;}
    public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    public User getAssignedOfficer(){return assignedOfficer;}
    public void setAssignedOfficer(User assignedOfficer){this.assignedOfficer=assignedOfficer;}
    public Priority getPriority(){return priority;}
    public void setPriority(Priority priority){this.priority=priority;}
    public LocalDateTime getResolutionDeadline(){return resolutionDeadline;}
    public void setResolutionDeadline(LocalDateTime resolutionDeadline){this.resolutionDeadline=resolutionDeadline;}
    public String getResolutionNotes(){return resolutionNotes;}
    public void setResolutionNotes(String resolutionNotes){this.resolutionNotes=resolutionNotes;}
    public String getResolutionImagePath(){return resolutionImagePath;}
    public void setResolutionImagePath(String resolutionImagePath){this.resolutionImagePath=resolutionImagePath;}
    public Integer getReopenedCount(){return reopenedCount;}
    public void setReopenedCount(Integer reopenedCount){this.reopenedCount=reopenedCount;}
}
