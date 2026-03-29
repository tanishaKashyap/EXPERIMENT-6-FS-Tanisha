package com.example.studentmanagement.Repository;
import com.example.studentmanagement.Model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends MongoRepository<Course, String> {

    // Find by course name
    Optional<Course> findByCourseName(String courseName);

    // Find by course code
    Optional<Course> findByCourseCode(String courseCode);

    // Find courses by department ID
    List<Course> findByDepartmentId(String departmentId);

    // Find courses with credits greater than given value
    List<Course> findByCreditsGreaterThan(Integer credits);

    // Pagination
    Page<Course> findAll(Pageable pageable);

    // Search by partial course name
    List<Course> findByCourseNameContainingIgnoreCase(String keyword);
}
