package com.example.ex1ss18.service;
import com.example.ex1ss18.entity.User;
import com.example.ex1ss18.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(
            UserRepository userRepository
    ) {
        this.userRepository = userRepository;
    }

    // GET CURRENT USER
    public User getCurrentUser(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    // UPDATE ROLE
    public User updateRole(
            Long userId,
            String role
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // VALIDATE ROLE
        if (
                !role.equals("ROLE_ADMIN") &&
                        !role.equals("ROLE_STAFF") &&
                        !role.equals("ROLE_CUSTOMER")
        ) {
            throw new RuntimeException("Invalid role");
        }

        user.setRole(role);

        return userRepository.save(user);
    }
}


