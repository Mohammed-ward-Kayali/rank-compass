package com.rankcompass.tracker_service.service;

import com.rankcompass.tracker_service.dto.CreateUserRequest;
import com.rankcompass.tracker_service.dto.UserResponse;
import com.rankcompass.tracker_service.entity.User;
import com.rankcompass.tracker_service.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        if (userRepository.findByCfHandle(request.cfHandle()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Codeforces handle already registered");
        }

        User user = new User(request.username(), request.email(), request.cfHandle());
        User saved = userRepository.save(user);
        return UserResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return UserResponse.from(user);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserByCfHandle(String cfHandle) {
        User user = userRepository.findByCfHandle(cfHandle)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return UserResponse.from(user);
    }
}