package com.example.studentmanagement;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity 
public class Student {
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
    public Student(String name,int age,String email){
        this.name=name;
        this.age=age;
        this.email=email;
    }
}

