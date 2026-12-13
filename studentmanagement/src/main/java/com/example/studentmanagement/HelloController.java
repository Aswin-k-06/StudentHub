
package com.example.studentmanagement;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@RestController
public class HelloController {

    private final StudentService service;

    public HelloController(StudentService service) {
        this.service = service;
    }

    private StudentResponseDTO convertToDTO(Student student) {
        StudentResponseDTO dto = new StudentResponseDTO();

        dto.id = student.id;
        dto.name = student.name;
        dto.age = student.age;
        dto.email = student.email;

        return dto;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }

    @GetMapping("/hello/{id}/{courses}/{course}")
    public String hello(
            @PathVariable int id,
            @PathVariable String courses,
            @PathVariable int course) {
        return "hello world " + id + "bye " + course + courses + "12";
    }

    @GetMapping("/hello/student/{id}")
    public String m(@PathVariable int id) {
        return "returning resukts for student with id" + id;
    }

    @GetMapping("/hello/search")
    public String ma(@RequestParam String name) {
        return "fetching results for student of name" + name;
    }

    @GetMapping("/student/filter")
    public String ma(
            @RequestParam String name,
            @RequestParam(required = false) Integer age) {

        if (age == null) {
            return "name : " + name + " age : has not been provided";
        }

        return "name : " + name + " age : " + age;
    }

    // CREATE STUDENT
    @PostMapping("/student")
    public ResponseEntity<StudentResponseDTO> s(
            @Valid @RequestBody StudentDTO dto) {

        Student student = new Student();
        student.name = dto.name;
        student.age = dto.age;
        student.email = dto.email;

        Student saved = service.addStudent(student, dto.departmentId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDTO(saved));
    }

    // UPDATE STUDENT AGE
    @PutMapping("/student/{id}/age")
    public ResponseEntity<String> updateStudentAge(
            @PathVariable int id,
            @RequestParam int age) {

        int updated = service.updateStudentAge(id, age);

        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Student age updated successfully");
    }

    // ADVANCED SEARCH
    @GetMapping("/student/search/advanced")
    public ResponseEntity<List<StudentResponseDTO>> advancedSearch(
            @RequestParam int age,
            @RequestParam String name,
            @RequestParam String domain) {

        List<Student> students =
                service.searchStudents(age, name, domain);

        List<StudentResponseDTO> result = students.stream()
                .map(this::convertToDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/age/less")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsYoungerThan(
            @RequestParam int age) {

        List<StudentResponseDTO> result =
                service.getStudentsYoungerThan(age).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/age/between")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsBetweenAges(
            @RequestParam int minAge,
            @RequestParam int maxAge) {

        List<StudentResponseDTO> result =
                service.getStudentsBetweenAges(minAge, maxAge).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/sort/age")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsSortedByAge() {

        List<StudentResponseDTO> result =
                service.getStudentsSortedByAge().stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/age/atleast")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsAtLeastAge(
            @RequestParam int age) {

        List<StudentResponseDTO> result =
                service.getStudentsAtLeastAge(age).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/age/greater")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsOlderThan(
            @RequestParam int age) {

        List<StudentResponseDTO> result =
                service.getStudentsOlderThan(age).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/search/contains")
    public ResponseEntity<List<StudentResponseDTO>> searchStudentsContaining(
            @RequestParam String name) {

        List<StudentResponseDTO> result =
                service.searchStudentsByName(name).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/search")
    public ResponseEntity<List<StudentResponseDTO>> searchStudents(
            @RequestParam String name) {

        List<StudentResponseDTO> result =
                service.getStudentsByName(name).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    // PAGINATION AND SORTING
    @GetMapping("/student")
    public ResponseEntity<Page<StudentResponseDTO>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (!sortBy.equals("id") &&
                !sortBy.equals("name") &&
                !sortBy.equals("age") &&
                !sortBy.equals("email")) {

            throw new IllegalArgumentException("Invalid sorting field");
        }

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100");
        }

        Sort.Direction sortDirection;

        if (direction.equalsIgnoreCase("desc")) {
            sortDirection = Sort.Direction.DESC;
        } else {
            sortDirection = Sort.Direction.ASC;
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        Page<StudentResponseDTO> students =
                service.getAllStudents(pageable)
                        .map(this::convertToDTO);

        return ResponseEntity.ok(students);
    }

    // GET STUDENT BY ID
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> ma(@PathVariable int id) {

        Student student = service.getById(id);

        return ResponseEntity.ok(convertToDTO(student));
    }

    // UPDATE STUDENT INCLUDING DEPARTMENT
    @PutMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> updatestudent(
            @PathVariable int id,
            @Valid @RequestBody StudentDTO dto) {

        Student st = new Student();
        st.name = dto.name;
        st.age = dto.age;
        st.email = dto.email;

        Student k = service.update(id, st, dto.departmentId);

        return ResponseEntity.ok(convertToDTO(k));
    }

    // DELETE STUDENT
    @DeleteMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> deleteStudent(
            @PathVariable int id) {

        Student s = service.delete(id);

        return ResponseEntity.ok(convertToDTO(s));
    }
}
