package com.fsad.studentmanagement.dto;

public class UserProfileResponse {

    private Long id;
    private String fullName;
    private String username;
    private String email;

    public UserProfileResponse(Long id, String fullName, String username, String email) {
        this.id = id;
        this.fullName = fullName;
        this.username = username;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
