package com.example.studentmanagement;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class StudentDTO {
    @NotBlank(message="this field cannot be blank")
    public String name;
    @Min(value=1,message = "cannot be less than 1")
    public int age;
    @NotBlank(message="this field cannot be blank")
    @Email(message ="enter a valid email")
    public String email;
    @NotNull(message = "Department ID is required")
    public Integer departmentId;
}