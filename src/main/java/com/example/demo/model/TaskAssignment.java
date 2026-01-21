package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "task_assignment")
public class TaskAssignment {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne
    @JoinColumn(name = "mentee_id", nullable = false)
    private User mentee;

    @Column(nullable = false, length = 40)
    private String status = "ASSIGNED";

    @Column(name = "mentee_completed_at")
    private LocalDateTime menteeCompletedAt;

    @Column(name = "mentor_confirmed_at")
    private LocalDateTime mentorConfirmedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public TaskAssignment() {
    }

    public TaskAssignment(Task task, User mentee, String status) {
        this.task = task;
        this.mentee = mentee;
        this.status = status;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // ---------------------- Getters & Setters ----------------------

    public UUID getId() {
        return id;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getMentee() {
        return mentee;
    }

    public void setMentee(User mentee) {
        this.mentee = mentee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getMenteeCompletedAt() {
        return menteeCompletedAt;
    }

    public void setMenteeCompletedAt(LocalDateTime menteeCompletedAt) {
        this.menteeCompletedAt = menteeCompletedAt;
    }

    public LocalDateTime getMentorConfirmedAt() {
        return mentorConfirmedAt;
    }

    public void setMentorConfirmedAt(LocalDateTime mentorConfirmedAt) {
        this.mentorConfirmedAt = mentorConfirmedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
