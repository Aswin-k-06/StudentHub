package com.example.studentmanagement;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity 
public class Student {
    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;
    
    @NotBlank(message = "Name is required")
    public String name;

    @Min(value = 1, message = "Age must be at least 1")
    public int age;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    public String email;
    
    public Student(){

    }
    public Student(String name, int age, String email, Department department) {
    this.name = name;
    this.age = age;
    this.email = email;
    this.department = department;
}
public Department getDepartment() {
    return department;
}

public void setDepartment(Department department) {
    this.department = department;
}
}

