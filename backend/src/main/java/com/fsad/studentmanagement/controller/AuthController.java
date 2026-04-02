package com.fsad.studentmanagement.controller;

import com.fsad.studentmanagement.dto.LoginRequest;
import com.fsad.studentmanagement.dto.RegisterRequest;
import com.fsad.studentmanagement.entity.UserAccount;
import com.fsad.studentmanagement.service.UserAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserAccountService userAccountService;

    public AuthController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        String validationMessage = validateRegisterRequest(registerRequest);
        if (validationMessage != null) {
            return buildMessage(validationMessage, HttpStatus.BAD_REQUEST);
        }
        if (userAccountService.existsByUsername(registerRequest.getUsername())) {
            return buildMessage("Username already exists", HttpStatus.BAD_REQUEST);
        }
        if (userAccountService.existsByEmail(registerRequest.getEmail())) {
            return buildMessage("Email already exists", HttpStatus.BAD_REQUEST);
        }

        UserAccount savedUser = userAccountService.registerUser(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userAccountService.toProfileResponse(savedUser));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        if (loginRequest == null || isBlank(loginRequest.getUsername()) || isBlank(loginRequest.getPassword())) {
            return buildMessage("Username and password are required", HttpStatus.BAD_REQUEST);
        }

        Optional<UserAccount> userAccount = userAccountService.login(loginRequest.getUsername(), loginRequest.getPassword());
        if (userAccount.isEmpty()) {
            return buildMessage("Invalid username or password", HttpStatus.UNAUTHORIZED);
        }

        return ResponseEntity.ok(userAccountService.toLoginResponse(userAccount.get()));
    }

    private String validateRegisterRequest(RegisterRequest registerRequest) {
        if (registerRequest == null) {
            return "Request body is required";
        }
        if (isBlank(registerRequest.getFullName())) {
            return "Full name is required";
        }
        if (isBlank(registerRequest.getUsername())) {
            return "Username is required";
        }
        if (isBlank(registerRequest.getEmail())) {
            return "Email is required";
        }
        if (isBlank(registerRequest.getPassword())) {
            return "Password is required";
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private ResponseEntity<Map<String, String>> buildMessage(String message, HttpStatus status) {
        Map<String, String> body = new HashMap<>();
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}
