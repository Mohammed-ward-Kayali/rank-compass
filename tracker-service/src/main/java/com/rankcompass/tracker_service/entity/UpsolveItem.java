package com.rankcompass.tracker_service.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
    name = "upsolve_items",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_upsolve_user_problem",
        columnNames = {"user_id", "contest_id", "problem_index"}
    )
)
public class UpsolveItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "contest_id", nullable = false)
    private Integer contestId;

    @Column(name = "problem_index", nullable = false, length = 10)
    private String problemIndex;

    @Column(name = "raw_rating")
    private Integer rawRating;

    @Column(nullable = false, length = 30)
    private String status = "QUEUED";

    @Column(name = "felt_difficulty", length = 20)
    private String feltDifficulty;

    @Column(name = "added_at", nullable = false, updatable = false)
    private Instant addedAt;

    @Column(name = "solved_at")
    private Instant solvedAt;

    protected UpsolveItem() {}

    public UpsolveItem(User user, Integer contestId, String problemIndex, Integer rawRating) {
        this.user = user;
        this.contestId = contestId;
        this.problemIndex = problemIndex;
        this.rawRating = rawRating;
    }

    @PrePersist
    protected void onCreate() {
        this.addedAt = Instant.now();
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

    public String getProblemIndex() {
        return problemIndex;
    }

    public Integer getRawRating() {
        return rawRating;
    }

    public String getStatus() {
        return status;
    }

    public String getFeltDifficulty() {
        return feltDifficulty;
    }

    public Instant getAddedAt() {
        return addedAt;
    }

    public Instant getSolvedAt() {
        return solvedAt;
    }

    public void setRawRating(Integer rawRating) {
        this.rawRating = rawRating;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setFeltDifficulty(String feltDifficulty) {
        this.feltDifficulty = feltDifficulty;
    }

    public void setSolvedAt(Instant solvedAt) {
        this.solvedAt = solvedAt;
    }
}