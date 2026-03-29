package com.example.the_foundation.Service;

import com.example.the_foundation.Entity.User;
import com.example.the_foundation.Exception.UserNotFoundException;
import com.example.the_foundation.Repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register User
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // Get User by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id: " + id));
    }
}