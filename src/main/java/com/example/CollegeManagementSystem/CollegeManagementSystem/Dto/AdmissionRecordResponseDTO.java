package com.example.CollegeManagementSystem.CollegeManagementSystem.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdmissionRecordResponseDTO {

    private Long id;
    private BigDecimal fees;
    private Long studentId;
    private String studentName;
}
