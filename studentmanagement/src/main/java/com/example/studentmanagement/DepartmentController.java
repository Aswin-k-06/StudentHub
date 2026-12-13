
package com.example.studentmanagement;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // Add department
    @PostMapping
    public Department addDepartment(@RequestBody Department department) {
        return service.saveDepartment(department);
    }

    // Get all departments
    @GetMapping
    public List<Department> getAllDepartments() {
        return service.getAllDepartments();
    }

    // Get department with its students
    @GetMapping("/{id}/students")
    public DepartmentResponseDTO getDepartmentWithStudents(@PathVariable int id) {

        Department department = service.getDepartmentById(id);

        DepartmentResponseDTO dto = new DepartmentResponseDTO();
        dto.id = department.getId();
        dto.name = department.getName();

        dto.students = department.getStudents().stream()
                .map(student -> {
                    StudentResponseDTO studentDTO = new StudentResponseDTO();
                    studentDTO.id = student.id;
                    studentDTO.name = student.name;
                    studentDTO.age = student.age;
                    studentDTO.email = student.email;
                    return studentDTO;
                })
                .toList();

        return dto;
    }
}
