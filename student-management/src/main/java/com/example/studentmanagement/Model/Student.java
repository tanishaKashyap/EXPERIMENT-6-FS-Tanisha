package com.example.studentmanagement.Model;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    private String id;

    @NotBlank
    private String name;

    @Indexed(unique = true)
    @Email
    private String email;

    private Integer age;

    private String course;

    private String departmentId;

    private LocalDateTime createdAt = LocalDateTime.now();
}