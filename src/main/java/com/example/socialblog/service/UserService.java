package com.example.socialblog.service;

import com.example.socialblog.entity.User;
import com.example.socialblog.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }

    public User register(User user) {
        // NOTE: In production, hash the password. This is minimal demo only.
        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
