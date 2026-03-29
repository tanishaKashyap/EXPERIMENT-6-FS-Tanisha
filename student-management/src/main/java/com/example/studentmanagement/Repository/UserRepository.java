package com.example.studentmanagement.Repository;

import com.example.studentmanagement.Model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {

    // Login support
    Optional<User> findByEmail(String email);

    // Active users
    List<User> findByActiveTrue();

    // Find users by role
    List<User> findByRolesContaining(String role);
}
