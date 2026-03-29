package com.example.studentmanagement.Model;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "departments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    private String id;

    @NotBlank
    @Indexed(unique = true)
    private String departmentName;

    @NotBlank
    private String departmentCode;

    private String hodName;   // Head of Department

    private String description;

    private LocalDateTime createdAt = LocalDateTime.now();
}