package com.example.the_foundation.Repository;

import com.example.the_foundation.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}