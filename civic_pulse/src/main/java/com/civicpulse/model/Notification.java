package com.civicpulse.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="notifications")
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="user_id")
    private User user;

    private String title;

    @Column(length=2000)
    private String body;

    private Instant sentAt;

    private boolean readFlag;

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    public String getTitle(){return title;}
    public void setTitle(String title){this.title=title;}
    public String getBody(){return body;}
    public void setBody(String body){this.body=body;}
    public Instant getSentAt(){return sentAt;}
    public void setSentAt(Instant sentAt){this.sentAt=sentAt;}
    public boolean isReadFlag(){return readFlag;}
    public void setReadFlag(boolean readFlag){this.readFlag=readFlag;}
}
