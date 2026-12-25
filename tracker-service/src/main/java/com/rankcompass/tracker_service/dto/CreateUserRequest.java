package com.rankcompass.tracker_service.dto;

public record CreateUserRequest(
    String username,
    String email,
    String cfHandle
) {}