package com.example.studentmanagement.Model;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    private String id;

    @NotBlank
    private String courseName;

    @Indexed(unique = true)
    private String courseCode;

    private Integer credits;

    private String departmentId;

    private LocalDateTime createdAt = LocalDateTime.now();
}