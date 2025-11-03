package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "User", description = "User APIs")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'MODERATOR')")
    @Operation(summary = "Get User Profile", description = "Get current user profile")
    public ResponseEntity<String> getUserProfile() {
        log.info("Get user profile request");
        return ResponseEntity.ok("User Profile - Accessible by USER, ADMIN, and MODERATOR");
    }

    @GetMapping("/{username}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN', 'MODERATOR')")
    @Operation(summary = "Get User by Username", description = "Get user details by username")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        log.info("Get user by username request: {}", username);
        User user = userService.getUserByUsername(username);
        return ResponseEntity.ok(user);
    }
}