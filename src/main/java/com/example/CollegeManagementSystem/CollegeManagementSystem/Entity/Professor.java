package com.example.CollegeManagementSystem.CollegeManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @OneToMany(mappedBy = "professor")
    private List<Subject> subjects = new ArrayList<>();

    @ManyToMany()
    private List<Student> students = new ArrayList<>();
}
