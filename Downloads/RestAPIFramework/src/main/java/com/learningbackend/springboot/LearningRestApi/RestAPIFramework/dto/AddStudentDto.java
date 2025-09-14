package com.learningbackend.springboot.LearningRestApi.RestAPIFramework.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentDto {
    @NotBlank(message="Name should not be empty")
    @Size(min=2, message="Name should have at least 2 characters")
    private String name;
    @Email
    @NotBlank(message="Email should not be empty")
    private String email;
}
