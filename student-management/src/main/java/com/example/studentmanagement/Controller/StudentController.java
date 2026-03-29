package com.example.studentmanagement.Controller;
import com.example.studentmanagement.DTOS.StudentDTO;
import com.example.studentmanagement.Model.Student;
import com.example.studentmanagement.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public StudentDTO create(@Valid @RequestBody StudentDTO dto) {
        Student student = new Student(
                null,
                dto.getName(),
                dto.getEmail(),
                dto.getAge(),
                dto.getCourse(),
                dto.getDepartmentId(),
                null
        );

        Student saved = service.create(student);
        dto.setId(saved.getId());
        return dto;
    }

    @GetMapping
    public List<StudentDTO> getAll() {
        return service.getAll()
                .stream()
                .map(student -> new StudentDTO(
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        student.getAge(),
                        student.getCourse(),
                        student.getDepartmentId()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public StudentDTO getById(@PathVariable String id) {
        Student student = service.getById(id);

        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse(),
                student.getDepartmentId()
        );
    }

    @PutMapping("/{id}")
    public StudentDTO update(@PathVariable String id,
                             @RequestBody StudentDTO dto) {

        Student updated = new Student(
                id,
                dto.getName(),
                dto.getEmail(),
                dto.getAge(),
                dto.getCourse(),
                dto.getDepartmentId(),
                null
        );

        Student saved = service.update(id, updated);
        dto.setId(saved.getId());
        return dto;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Student deleted successfully";
    }
}