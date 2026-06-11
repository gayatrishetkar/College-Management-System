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
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @ManyToMany(mappedBy = "students")
    private List<Professor> professors = new ArrayList<>();

    @ManyToMany(mappedBy = "students")
    private List<Subject> subjects = new ArrayList<>();

    @OneToOne(mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private AdmissionRecord admissionRecord;
}
