package com.civicpulse.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="feedback")
public class Feedback {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="complaint_id")
    private Complaint complaint;

    @ManyToOne @JoinColumn(name="user_id")
    private User user;

    private int rating;

    @Column(length=2000)
    private String comment;

    private Instant createdAt;

    // getters/setters ...
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Complaint getComplaint(){return complaint;}
    public void setComplaint(Complaint complaint){this.complaint=complaint;}
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    public int getRating(){return rating;}
    public void setRating(int rating){this.rating=rating;}
    public String getComment(){return comment;}
    public void setComment(String comment){this.comment=comment;}
    public Instant getCreatedAt(){return createdAt;}
    public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
}
