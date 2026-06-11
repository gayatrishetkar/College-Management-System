package com.example.CollegeManagementSystem.CollegeManagementSystem.Repository;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
