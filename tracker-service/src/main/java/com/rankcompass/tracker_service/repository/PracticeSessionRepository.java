package com.rankcompass.tracker_service.repository;

import com.rankcompass.tracker_service.entity.PracticeSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PracticeSessionRepository extends JpaRepository<PracticeSession, Long> {
    List<PracticeSession> findByUserIdOrderByCreatedAtDesc(Long userId);
}