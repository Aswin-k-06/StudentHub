
package com.example.studentmanagement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import jakarta.validation.Valid;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@Tag(name = "Students", description = "Student management APIs")
@RestController
public class HelloController {
    private static final Logger logger =
        LoggerFactory.getLogger(HelloController.class);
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

    @Operation(summary = "Hello", description = "Returns a greeting message")
    @ApiResponse(responseCode = "200", description = "Greeting returned successfully")
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Spring Boot!";
    }

    @Operation(summary = "Welcome", description = "Returns a welcome message")
    @ApiResponse(responseCode = "200", description = "Welcome message returned successfully")
    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }

    @Operation(summary = "Hello with path variables", description = "Returns a message using the supplied ID and course values")
    @ApiResponse(responseCode = "200", description = "Message returned successfully")
    @GetMapping("/hello/{id}/{courses}/{course}")
    public String hello(
            @PathVariable int id,
            @PathVariable String courses,
            @PathVariable int course) {
        return "hello world " + id + "bye " + course + courses + "12";
    }

    @Operation(summary = "Get student greeting", description = "Returns a message for the supplied student ID")
    @ApiResponse(responseCode = "200", description = "Message returned successfully")
    @GetMapping("/hello/student/{id}")
    public String m(@PathVariable int id) {
        return "returning resukts for student with id" + id;
    }

    @Operation(summary = "Search student by name", description = "Returns a message using the supplied student name")
    @ApiResponse(responseCode = "200", description = "Message returned successfully")
    @GetMapping("/hello/search")
    public String ma(@RequestParam String name) {
        return "fetching results for student of name" + name;
    }

    @Operation(summary = "Filter student information", description = "Returns the supplied name and optional age")
    @ApiResponse(responseCode = "200", description = "Filter information returned successfully")
    @GetMapping("/student/filter")
    public String ma(
            @RequestParam String name,
            @RequestParam(required = false) Integer age) {

        if (age == null) {
            return "name : " + name + " age : has not been provided";
        }

        return "name : " + name + " age : " + age;
    }

    @Operation(
            summary = "Create a student",
            description = "Creates a new student and assigns them to an existing department"
    )
    @ApiResponse(responseCode = "201", description = "Student created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid student data or department ID")
    @PostMapping("/student")
    public ResponseEntity<StudentResponseDTO> s(
            @Valid @RequestBody StudentDTO dto) {

        Student student = new Student();
        student.name = dto.name;
        student.age = dto.age;
        student.email = dto.email;

        Student saved = service.addStudent(student, dto.departmentId);
        logger.info("Student created successfully with ID: {}", saved.id);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDTO(saved));
    }

    @Operation(summary = "Update student age", description = "Updates the age of a student using their ID")
    @ApiResponse(responseCode = "200", description = "Student age updated successfully")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @PutMapping("/student/{id}/age")
    public ResponseEntity<String> updateStudentAge(
            @PathVariable int id,
            @RequestParam int age) {

        int updated = service.updateStudentAge(id, age);
        logger.info("Student updated successfully with ID: {}", id);
        if (updated == 0) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Student age updated successfully");
    }

    @Operation(summary = "Advanced student search", description = "Searches students using age, name and email domain")
    @ApiResponse(responseCode = "200", description = "Search results returned successfully")
    @GetMapping("/student/search/advanced")
    public ResponseEntity<List<StudentResponseDTO>> advancedSearch(
            @RequestParam int age,
            @RequestParam String name,
            @RequestParam String domain) {

        List<Student> students = service.searchStudents(age, name, domain);

        List<StudentResponseDTO> result = students.stream()
                .map(this::convertToDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get younger students", description = "Retrieves students younger than the specified age")
    @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
    @GetMapping("/student/age/less")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsYoungerThan(
            @RequestParam int age) {

        List<StudentResponseDTO> result =
                service.getStudentsYoungerThan(age).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get students within age range", description = "Retrieves students between the specified minimum and maximum ages")
    @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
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

    @Operation(summary = "Sort students by age", description = "Retrieves students sorted by age")
    @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
    @GetMapping("/student/sort/age")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsSortedByAge() {

        List<StudentResponseDTO> result =
                service.getStudentsSortedByAge().stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get students at least a certain age", description = "Retrieves students whose age is greater than or equal to the supplied age")
    @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
    @GetMapping("/student/age/atleast")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsAtLeastAge(
            @RequestParam int age) {

        List<StudentResponseDTO> result =
                service.getStudentsAtLeastAge(age).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get older students", description = "Retrieves students older than the specified age")
    @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
    @GetMapping("/student/age/greater")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsOlderThan(
            @RequestParam int age) {

        List<StudentResponseDTO> result =
                service.getStudentsOlderThan(age).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Search students by partial name", description = "Finds students whose names contain the supplied text")
    @ApiResponse(responseCode = "200", description = "Search results returned successfully")
    @GetMapping("/student/search/contains")
    public ResponseEntity<List<StudentResponseDTO>> searchStudentsContaining(
            @RequestParam String name) {

        List<StudentResponseDTO> result =
                service.searchStudentsByName(name).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Search students by exact name", description = "Finds students matching the supplied name")
    @ApiResponse(responseCode = "200", description = "Search results returned successfully")
    @GetMapping("/student/search")
    public ResponseEntity<List<StudentResponseDTO>> searchStudents(
            @RequestParam String name) {

        List<StudentResponseDTO> result =
                service.getStudentsByName(name).stream()
                        .map(this::convertToDTO)
                        .toList();

        return ResponseEntity.ok(result);
    }

    @Operation(
            summary = "Get all students",
            description = "Retrieves students with pagination and sorting"
    )
    @ApiResponse(responseCode = "200", description = "Students retrieved successfully")
    @ApiResponse(responseCode = "400", description = "Invalid pagination or sorting parameters")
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

    @Operation(summary = "Get student by ID", description = "Retrieves a student using their unique ID")
    @ApiResponse(responseCode = "200", description = "Student retrieved successfully")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> ma(@PathVariable int id) {

        Student student = service.getById(id);

        return ResponseEntity.ok(convertToDTO(student));
    }

    @Operation(
            summary = "Update a student",
            description = "Updates student details and their department using the student ID"
    )
    @ApiResponse(responseCode = "200", description = "Student updated successfully")
    @ApiResponse(responseCode = "400", description = "Invalid student data or department ID")
    @ApiResponse(responseCode = "404", description = "Student not found")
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

    @Operation(summary = "Delete a student", description = "Deletes a student using their unique ID")
    @ApiResponse(responseCode = "200", description = "Student deleted successfully")
    @ApiResponse(responseCode = "404", description = "Student not found")
    @DeleteMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> deleteStudent(
            @PathVariable int id) {

        Student s = service.delete(id);
        logger.info("Student deleted successfully with ID: {}", s.id);
        return ResponseEntity.ok(convertToDTO(s));
    }
}
