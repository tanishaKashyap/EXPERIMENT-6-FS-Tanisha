package com.example.studentmanagement.Controller;

import com.example.studentmanagement.DTOS.DepartmentDTO;
import com.example.studentmanagement.Model.Department;
import com.example.studentmanagement.Service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public DepartmentDTO create(@Valid @RequestBody DepartmentDTO dto) {
        Department department = new Department(
                null,
                dto.getDepartmentName(),
                dto.getDepartmentCode(),
                dto.getHodName(),
                dto.getDescription(),
                null
        );

        Department saved = service.create(department);
        dto.setId(saved.getId());
        return dto;
    }

    @GetMapping
    public List<DepartmentDTO> getAll() {
        return service.getAll()
                .stream()
                .map(dep -> new DepartmentDTO(
                        dep.getId(),
                        dep.getDepartmentName(),
                        dep.getDepartmentCode(),
                        dep.getHodName(),
                        dep.getDescription()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public DepartmentDTO getById(@PathVariable String id) {
        Department dep = service.getById(id);

        return new DepartmentDTO(
                dep.getId(),
                dep.getDepartmentName(),
                dep.getDepartmentCode(),
                dep.getHodName(),
                dep.getDescription()
        );
    }

    @PutMapping("/{id}")
    public DepartmentDTO update(@PathVariable String id,
                                @RequestBody DepartmentDTO dto) {

        Department department = new Department(
                id,
                dto.getDepartmentName(),
                dto.getDepartmentCode(),
                dto.getHodName(),
                dto.getDescription(),
                null
        );

        Department saved = service.update(id, department);
        dto.setId(saved.getId());
        return dto;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Department deleted successfully";
    }
}