package com.example.studentmanagement.Controller;
import com.example.studentmanagement.DTOS.CourseDTO;
import com.example.studentmanagement.Model.Course;
import com.example.studentmanagement.Service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public CourseDTO create(@Valid @RequestBody CourseDTO dto) {

        Course course = new Course(
                null,
                dto.getCourseName(),
                dto.getCourseCode(),
                dto.getCredits(),
                dto.getDepartmentId(),
                null
        );

        Course saved = service.create(course);
        dto.setId(saved.getId());
        return dto;
    }

    @GetMapping
    public List<CourseDTO> getAll() {
        return service.getAll()
                .stream()
                .map(course -> new CourseDTO(
                        course.getId(),
                        course.getCourseName(),
                        course.getCourseCode(),
                        course.getCredits(),
                        course.getDepartmentId()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CourseDTO getById(@PathVariable String id) {
        Course course = service.getById(id);

        return new CourseDTO(
                course.getId(),
                course.getCourseName(),
                course.getCourseCode(),
                course.getCredits(),
                course.getDepartmentId()
        );
    }

    @PutMapping("/{id}")
    public CourseDTO update(@PathVariable String id,
                            @RequestBody CourseDTO dto) {

        Course updated = new Course(
                id,
                dto.getCourseName(),
                dto.getCourseCode(),
                dto.getCredits(),
                dto.getDepartmentId(),
                null
        );

        Course saved = service.update(id, updated);
        dto.setId(saved.getId());
        return dto;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Course deleted successfully";
    }
}