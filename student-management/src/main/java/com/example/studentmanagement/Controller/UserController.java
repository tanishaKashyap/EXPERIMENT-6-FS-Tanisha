package com.example.studentmanagement.Controller;
import com.example.studentmanagement.DTOS.UserDTO;
import com.example.studentmanagement.Model.User;
import com.example.studentmanagement.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserDTO create(@Valid @RequestBody UserDTO dto) {

        User user = new User(
                null,
                dto.getFullName(),
                dto.getEmail(),
                null,
                dto.getRoles(),
                dto.getActive(),
                null
        );

        User saved = service.create(user);
        dto.setId(saved.getId());
        return dto;
    }

    @GetMapping
    public List<UserDTO> getAll() {
        return service.getAll()
                .stream()
                .map(user -> new UserDTO(
                        user.getId(),
                        user.getFullName(),
                        user.getEmail(),
                        user.getRoles(),
                        user.getActive()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UserDTO getById(@PathVariable String id) {
        User user = service.getById(id);

        return new UserDTO(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRoles(),
                user.getActive()
        );
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "User deleted successfully";
    }
}
