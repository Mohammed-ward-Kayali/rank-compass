package com.rankcompass.tracker_service.repository;

import com.rankcompass.tracker_service.entity.UpsolveItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UpsolveItemRepository extends JpaRepository<UpsolveItem, Long> {
    List<UpsolveItem> findByUserId(Long userId);
    List<UpsolveItem> findByUserIdAndStatus(Long userId, String status);
}