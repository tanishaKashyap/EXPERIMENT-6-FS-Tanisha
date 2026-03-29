package com.example.studentmanagement.Service;
import com.example.studentmanagement.Model.Department;
import com.example.studentmanagement.Repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public Department create(Department department) {
        return repository.save(department);
    }

    public List<Department> getAll() {
        return repository.findAll();
    }

    public Department getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    public Department update(String id, Department updated) {
        Department department = getById(id);

        department.setDepartmentName(updated.getDepartmentName());
        department.setDepartmentCode(updated.getDepartmentCode());
        department.setHodName(updated.getHodName());
        department.setDescription(updated.getDescription());

        return repository.save(department);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
