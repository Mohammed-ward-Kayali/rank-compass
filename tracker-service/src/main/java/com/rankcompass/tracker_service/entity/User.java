package com.rankcompass.tracker_service.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "cf_handle", nullable = false, unique = true)
    private String cfHandle;

    @Column(name = "current_rating", nullable = false)
    private Integer currentRating = 0;

    @Column(name = "target_rating", nullable = false)
    private Integer targetRating = 1200;

    @Column(name = "target_tier", nullable = false)
    private String targetTier = "PUPIL";

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected User() {}

    public User(String username, String email, String cfHandle) {
        this.username = username;
        this.email = email;
        this.cfHandle = cfHandle;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getCfHandle() {
        return cfHandle;
    }

    public Integer getCurrentRating() {
        return currentRating;
    }

    public Integer getTargetRating() {
        return targetRating;
    }

    public String getTargetTier() {
        return targetTier;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCfHandle(String cfHandle) {
        this.cfHandle = cfHandle;
    }

    public void setCurrentRating(Integer currentRating) {
        this.currentRating = currentRating;
    }

    public void setTargetRating(Integer targetRating) {
        this.targetRating = targetRating;
    }

    public void setTargetTier(String targetTier) {
        this.targetTier = targetTier;
    }
}