package com.example.CollegeManagementSystem.CollegeManagementSystem.Repository;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
