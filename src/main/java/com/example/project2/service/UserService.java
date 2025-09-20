package com.example.project2.service;

import com.example.project2.model.User;
import java.util.Optional;

public interface UserService {
    User registerNewUser(User user);
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
