package com.rankcompass.tracker_service.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
    name = "contest_checkins",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_checkin_user_contest",
        columnNames = {"user_id", "contest_id"}
    )
)
public class ContestCheckin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "contest_id", nullable = false)
    private Integer contestId;

    @Column(name = "first_unsolved_index", length = 10)
    private String firstUnsolvedIndex;

    @Column(name = "failure_reason", nullable = false, length = 30)
    private String failureReason;

    @Column(name = "felt_pressured", nullable = false)
    private boolean feltPressured = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected ContestCheckin() {}

    public ContestCheckin(User user, Integer contestId, String firstUnsolvedIndex, String failureReason, boolean feltPressured) {
        this.user = user;
        this.contestId = contestId;
        this.firstUnsolvedIndex = firstUnsolvedIndex;
        this.failureReason = failureReason;
        this.feltPressured = feltPressured;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Integer getContestId() {
        return contestId;
    }

    public String getFirstUnsolvedIndex() {
        return firstUnsolvedIndex;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public boolean isFeltPressured() {
        return feltPressured;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setFirstUnsolvedIndex(String firstUnsolvedIndex) {
        this.firstUnsolvedIndex = firstUnsolvedIndex;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public void setFeltPressured(boolean feltPressured) {
        this.feltPressured = feltPressured;
    }
}