package com.example.studentmanagement.Service;
import com.example.studentmanagement.Model.User;
import com.example.studentmanagement.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(User user) {
        return repository.save(user);
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public User getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User getByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User update(String id, User updated) {
        User user = getById(id);

        user.setFullName(updated.getFullName());
        user.setEmail(updated.getEmail());
        user.setRoles(updated.getRoles());
        user.setActive(updated.getActive());

        return repository.save(user);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}