package com.fsad.studentmanagement.service;

import com.fsad.studentmanagement.dto.LoginResponse;
import com.fsad.studentmanagement.dto.RegisterRequest;
import com.fsad.studentmanagement.dto.UserProfileResponse;
import com.fsad.studentmanagement.entity.UserAccount;

import java.util.Optional;

public interface UserAccountService {

    UserAccount registerUser(RegisterRequest registerRequest);

    Optional<UserAccount> login(String username, String password);

    Optional<UserAccount> findById(Long id);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    LoginResponse toLoginResponse(UserAccount userAccount);

    UserProfileResponse toProfileResponse(UserAccount userAccount);
}
