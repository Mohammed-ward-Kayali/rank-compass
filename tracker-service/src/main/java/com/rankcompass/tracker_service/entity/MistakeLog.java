package com.rankcompass.tracker_service.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
    name = "mistake_logs",
    indexes = @Index(name = "idx_mistake_user_review", columnList = "user_id, next_review_date")
)
public class MistakeLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "upsolve_item_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private UpsolveItem upsolveItem;

    @Column(nullable = false, length = 30)
    private String category;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String note;

    @Column(name = "next_review_date")
    private LocalDate nextReviewDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected MistakeLog() {}

    public MistakeLog(User user, UpsolveItem upsolveItem, String category, String note, LocalDate nextReviewDate) {
        this.user = user;
        this.upsolveItem = upsolveItem;
        this.category = category;
        this.note = note;
        this.nextReviewDate = nextReviewDate;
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

    public UpsolveItem getUpsolveItem() {
        return upsolveItem;
    }

    public String getCategory() {
        return category;
    }

    public String getNote() {
        return note;
    }

    public LocalDate getNextReviewDate() {
        return nextReviewDate;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setUpsolveItem(UpsolveItem upsolveItem) {
        this.upsolveItem = upsolveItem;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setNextReviewDate(LocalDate nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }
}