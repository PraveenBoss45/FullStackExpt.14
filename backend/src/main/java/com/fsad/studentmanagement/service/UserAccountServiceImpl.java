package com.fsad.studentmanagement.service;

import com.fsad.studentmanagement.dto.LoginResponse;
import com.fsad.studentmanagement.dto.RegisterRequest;
import com.fsad.studentmanagement.dto.UserProfileResponse;
import com.fsad.studentmanagement.entity.UserAccount;
import com.fsad.studentmanagement.repository.UserAccountRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    private final UserAccountRepository userAccountRepository;

    public UserAccountServiceImpl(UserAccountRepository userAccountRepository) {
        this.userAccountRepository = userAccountRepository;
    }

    @Override
    public UserAccount registerUser(RegisterRequest registerRequest) {
        UserAccount userAccount = new UserAccount();
        userAccount.setFullName(registerRequest.getFullName());
        userAccount.setUsername(registerRequest.getUsername());
        userAccount.setEmail(registerRequest.getEmail());
        userAccount.setPassword(registerRequest.getPassword());
        return userAccountRepository.save(userAccount);
    }

    @Override
    public Optional<UserAccount> login(String username, String password) {
        return userAccountRepository.findByUsernameIgnoreCaseAndPassword(username, password);
    }

    @Override
    public Optional<UserAccount> findById(Long id) {
        return userAccountRepository.findById(id);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userAccountRepository.existsByUsernameIgnoreCase(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userAccountRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public LoginResponse toLoginResponse(UserAccount userAccount) {
        return new LoginResponse(userAccount.getId(), userAccount.getUsername(), userAccount.getFullName());
    }

    @Override
    public UserProfileResponse toProfileResponse(UserAccount userAccount) {
        return new UserProfileResponse(
                userAccount.getId(),
                userAccount.getFullName(),
                userAccount.getUsername(),
                userAccount.getEmail()
        );
    }
}
