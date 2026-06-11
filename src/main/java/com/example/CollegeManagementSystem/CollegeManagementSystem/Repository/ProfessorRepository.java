package com.example.CollegeManagementSystem.CollegeManagementSystem.Repository;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
