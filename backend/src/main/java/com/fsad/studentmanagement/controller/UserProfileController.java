package com.fsad.studentmanagement.controller;

import com.fsad.studentmanagement.service.UserAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserProfileController {

    private final UserAccountService userAccountService;

    public UserProfileController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserProfile(@PathVariable Long id) {
        return userAccountService.findById(id)
                .<ResponseEntity<?>>map(user -> ResponseEntity.ok(userAccountService.toProfileResponse(user)))
                .orElseGet(() -> buildMessage("User not found for id: " + id, HttpStatus.NOT_FOUND));
    }

    private ResponseEntity<Map<String, String>> buildMessage(String message, HttpStatus status) {
        Map<String, String> body = new HashMap<>();
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}
