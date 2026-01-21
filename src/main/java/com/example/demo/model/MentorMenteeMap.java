package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.*;

@Entity
@Table(
    name = "mentor_mentee_map",
    uniqueConstraints = @UniqueConstraint(columnNames = "mentee_id")
)
public class MentorMenteeMap {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "mentor_id", nullable = false)
    private User mentor;

    @ManyToOne
    @JoinColumn(name = "mentee_id", nullable = false)
    private User mentee;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    // -----------------------------------------------------
    // Constructors
    // -----------------------------------------------------
    public MentorMenteeMap() {}

    public MentorMenteeMap(User mentor, User mentee) {
        this.mentor = mentor;
        this.mentee = mentee;
    }

    // -----------------------------------------------------
    // Getters and Setters
    // -----------------------------------------------------
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public User getMentor() {
        return mentor;
    }

    public void setMentor(User mentor) {
        this.mentor = mentor;
    }

    public User getMentee() {
        return mentee;
    }

    public void setMentee(User mentee) {
        this.mentee = mentee;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
