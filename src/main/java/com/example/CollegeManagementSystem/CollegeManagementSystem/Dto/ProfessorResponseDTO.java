package com.example.CollegeManagementSystem.CollegeManagementSystem.Dto;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfessorResponseDTO {

    private Long id;
    private String name;
    private List<String> subjects;
    private Integer totalStudents;
}
