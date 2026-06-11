package com.example.CollegeManagementSystem.CollegeManagementSystem.Repository;

import com.example.CollegeManagementSystem.CollegeManagementSystem.Entity.AdmissionRecord;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
    boolean existsByStudentId(@NotNull Long studentId);
}
