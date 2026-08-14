
package com.example.userservice.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.userservice.client.IssueClient;
import com.example.userservice.dto.IssueSummaryResponse;
import com.example.userservice.dto.LoginRequest;
import com.example.userservice.dto.LoginResponse;
import com.example.userservice.dto.UserRequest;
import com.example.userservice.dto.UserResponse;
import com.example.userservice.entity.User;
import com.example.userservice.exception.DuplicateUserException;
import com.example.userservice.exception.InvalidLoginException;
import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.repository.UserRepository;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final IssueClient issueClient;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            IssueClient issueClient) {
        this.userRepository = userRepository;
        this.issueClient = issueClient;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new DuplicateUserException(
                    "User with email " + request.email() + " already exists");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email().toLowerCase());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setProfile(request.profile());
        user.setRole(request.role());

        return toResponse(userRepository.save(user));
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "User with ID " + userId + " not found"));

        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new InvalidLoginException(
                        "Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidLoginException("Invalid email or password");
        }

        return new LoginResponse("Login successful", toResponse(user));
    }

    @Transactional(readOnly = true)
    public List<IssueSummaryResponse> getIssuesByUserId(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "User with ID " + userId + " not found"));

        return issueClient.getIssuesByAssignee(userId);
    }

    @Transactional(readOnly = true)
    public List<IssueSummaryResponse> getIssuesByUsername(String username) {
        User user = userRepository.findByNameIgnoreCase(username)
                .orElseThrow(() -> new UserNotFoundException(
                        "User with name " + username + " not found"));

        return issueClient.getIssuesByAssignee(user.getUserId());
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getProfile(),
                user.getRole());
    }
}
