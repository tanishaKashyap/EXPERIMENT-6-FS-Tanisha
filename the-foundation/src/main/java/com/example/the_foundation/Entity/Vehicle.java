package com.example.the_foundation.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String registrationNo;

    private String model;

    // Many vehicles belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}