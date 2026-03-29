package com.example.studentmanagement.Service;
import com.example.studentmanagement.Model.Course;
import com.example.studentmanagement.Repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course create(Course course) {
        return repository.save(course);
    }

    public List<Course> getAll() {
        return repository.findAll();
    }

    public Page<Course> getAllPaginated(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Course getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public List<Course> getByDepartment(String departmentId) {
        return repository.findByDepartmentId(departmentId);
    }

    public Course update(String id, Course updated) {
        Course course = getById(id);

        course.setCourseName(updated.getCourseName());
        course.setCourseCode(updated.getCourseCode());
        course.setCredits(updated.getCredits());
        course.setDepartmentId(updated.getDepartmentId());

        return repository.save(course);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
