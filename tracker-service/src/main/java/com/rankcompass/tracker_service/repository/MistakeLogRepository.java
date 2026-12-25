package com.rankcompass.tracker_service.repository;

import com.rankcompass.tracker_service.entity.MistakeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface MistakeLogRepository extends JpaRepository<MistakeLog, Long> {
    List<MistakeLog> findByUserId(Long userId);
    List<MistakeLog> findByUserIdAndNextReviewDateLessThanEqual(Long userId, LocalDate date);
}