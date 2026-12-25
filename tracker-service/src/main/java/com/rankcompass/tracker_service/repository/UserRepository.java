package com.rankcompass.tracker_service.repository;

import com.rankcompass.tracker_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCfHandle(String cfHandle);
    boolean existsByEmail(String email);
}