package com.example.CollegeManagementSystem.CollegeManagementSystem.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProfessorRequestDTO {

    @NotBlank(message = "professor name cannot be blank")
    @Size(min = 5, max = 50, message = "professor name has to be in the range of [3,50]")
    private String name;
}
