package com.rankcompass.tracker_service.dto;

import com.rankcompass.tracker_service.entity.User;
import java.time.Instant;

public record UserResponse(
    Long id,
    String username,
    String email,
    String cfHandle,
    Integer currentRating,
    Integer targetRating,
    String targetTier,
    Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getCfHandle(),
            user.getCurrentRating(),
            user.getTargetRating(),
            user.getTargetTier(),
            user.getCreatedAt()
        );
    }
}