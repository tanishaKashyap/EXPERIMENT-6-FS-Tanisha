package com.example.studentmanagement.Repository;

import com.example.studentmanagement.Model.Department;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DepartmentRepository extends MongoRepository<Department, String> {

    // Find department by name
    Optional<Department> findByDepartmentName(String departmentName);

    // Find department by code
    Optional<Department> findByDepartmentCode(String departmentCode);
}
