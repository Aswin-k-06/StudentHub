package com.example.studentmanagement;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
@RestController
public class HelloController {
    private final StudentService service;
    public HelloController(StudentService service){
        this.service=service;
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
    @GetMapping ("/welcome")
    public String welcome(){
        return "welcome";
    }
    @GetMapping("/hello/{id}/{courses}/{course}")
    public String hello(@PathVariable int id,@PathVariable String courses,@PathVariable int course){
        return "hello world "+id +"bye " + course  + courses +"12";
    }
    @GetMapping("/hello/student/{id}")
    public String m(@PathVariable int id){
        return "returning resukts for student with id" + id;
    }
    @GetMapping("/hello/search")
    public String ma(@RequestParam String name){
        return "fetching results for student of name"+ name;
    }
    @GetMapping("/student/filter")
    public String ma(@RequestParam String name,@RequestParam(required=false) Integer age){
        if(age==null){
            return "name : "+name+" "+"age : has not been provided" ;
        }
        return "name : "+name+" "+"age : "+ age;
    }

        @PostMapping("/student")
    public ResponseEntity<StudentResponseDTO> s(
            @Valid @RequestBody StudentDTO dto) {

        Student student = new Student();
        student.name = dto.name;
        student.age = dto.age;
        student.email = dto.email;

        Student saved = service.addStudent(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDTO(saved));
    }
    @GetMapping("/student")
    public List<StudentResponseDTO> getstudent(){
        return service.getAllStudents()
        .stream()
        .map(this::convertToDTO)
        .toList();
    }
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> ma(@PathVariable int id) {

        Student student = service.getById(id);

        return ResponseEntity.ok(convertToDTO(student));
    }
    @PutMapping("/student/{id}")
    public ResponseEntity<StudentResponseDTO> updatestudent(@PathVariable int id,@Valid @RequestBody StudentDTO dto){
        Student st=new Student();
        st.name=dto.name;
        st.age=dto.age;
        st.email=dto.email;
        Student k=service.update(id, st);
        return ResponseEntity.ok(convertToDTO(k));
        
    }
    @DeleteMapping("/student/{id}")
public ResponseEntity<StudentResponseDTO> deleteStudent(@PathVariable int id) {
   Student s=service.delete(id);
    return ResponseEntity.ok(convertToDTO(s));
}
}