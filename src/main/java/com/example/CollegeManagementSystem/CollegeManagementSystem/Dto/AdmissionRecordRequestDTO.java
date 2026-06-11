package com.example.CollegeManagementSystem.CollegeManagementSystem.Dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdmissionRecordRequestDTO {

    @NotNull(message = "fees of the student cannot be null")
    @DecimalMax(value = "100000.00", message = "fees of a student cannot exceed 1 lakh")
    @DecimalMin(value = "10000.00", message = "fees of a student cannot be less than 10k")
    private BigDecimal fees;

    private Long studentId;
}
