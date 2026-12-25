package com.rankcompass.tracker_service.controller;

import com.rankcompass.tracker_service.dto.CreateUserRequest;
import com.rankcompass.tracker_service.dto.UserResponse;
import com.rankcompass.tracker_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        UserResponse created = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/handle/{cfHandle}")
    public ResponseEntity<UserResponse> getUserByCfHandle(@PathVariable String cfHandle) {
        return ResponseEntity.ok(userService.getUserByCfHandle(cfHandle));
    }
}