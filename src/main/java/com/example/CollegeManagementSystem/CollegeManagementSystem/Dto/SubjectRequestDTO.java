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
public class SubjectRequestDTO {

    @NotBlank(message = "subject title cannot be null")
    @Size(min = 3, max = 50, message = "subject title length has to be in the range of [3,50]")
    private String title;
}
