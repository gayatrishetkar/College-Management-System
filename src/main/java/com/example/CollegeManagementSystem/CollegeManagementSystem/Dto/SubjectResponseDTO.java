package com.example.CollegeManagementSystem.CollegeManagementSystem.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectResponseDTO {

    private Long id;

    private String title;

    private String professorName;

    private Long professorId;

    private Integer ListOfStudents;
}
