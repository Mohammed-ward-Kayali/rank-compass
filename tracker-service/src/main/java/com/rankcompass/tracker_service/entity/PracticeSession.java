package com.rankcompass.tracker_service.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.Instant;
import java.util.Map;

@Entity
@Table(
    name = "practice_sessions",
    indexes = @Index(name = "idx_session_user_created", columnList = "user_id, created_at")
)
public class PracticeSession {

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

    @Column(name = "playbook_mode", nullable = false, length = 40)
    private String playbookMode;

    @Column(name = "struggle_minutes", nullable = false)
    private Integer struggleMinutes = 0;

    @Column(name = "independence_level", nullable = false, length = 30)
    private String independenceLevel;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "session_metadata", columnDefinition = "jsonb")
    private Map<String, Object> sessionMetadata;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected PracticeSession() {}

    public PracticeSession(
        User user,
        Integer contestId,
        String problemIndex,
        String playbookMode,
        Integer struggleMinutes,
        String independenceLevel,
        Map<String, Object> sessionMetadata
    ) {
        this.user = user;
        this.contestId = contestId;
        this.problemIndex = problemIndex;
        this.playbookMode = playbookMode;
        this.struggleMinutes = struggleMinutes;
        this.independenceLevel = independenceLevel;
        this.sessionMetadata = sessionMetadata;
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

    public String getProblemIndex() {
        return problemIndex;
    }

    public String getPlaybookMode() {
        return playbookMode;
    }

    public Integer getStruggleMinutes() {
        return struggleMinutes;
    }

    public String getIndependenceLevel() {
        return independenceLevel;
    }

    public Map<String, Object> getSessionMetadata() {
        return sessionMetadata;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setStruggleMinutes(Integer struggleMinutes) {
        this.struggleMinutes = struggleMinutes;
    }

    public void setIndependenceLevel(String independenceLevel) {
        this.independenceLevel = independenceLevel;
    }

    public void setSessionMetadata(Map<String, Object> sessionMetadata) {
        this.sessionMetadata = sessionMetadata;
    }
}