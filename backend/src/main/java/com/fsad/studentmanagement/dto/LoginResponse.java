package com.fsad.studentmanagement.dto;

public class LoginResponse {

    private Long id;
    private String username;
    private String fullName;

    public LoginResponse(Long id, String username, String fullName) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }
}
