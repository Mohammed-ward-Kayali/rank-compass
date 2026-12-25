package com.rankcompass.tracker_service.repository;

import com.rankcompass.tracker_service.entity.ContestCheckin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ContestCheckinRepository extends JpaRepository<ContestCheckin, Long> {
    List<ContestCheckin> findByUserId(Long userId);
    Optional<ContestCheckin> findByUserIdAndContestId(Long userId, Integer contestId);
}