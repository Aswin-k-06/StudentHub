package com.example.studentmanagement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private StudentService service;
    @Test
void getById_shouldReturnStudent_whenStudentExists() {

    Student student = new Student();
    student.id = 1;
    student.name = "Rahul";
    student.age = 22;
    student.email = "rahul@gmail.com";

    when(repository.findById(1))
            .thenReturn(Optional.of(student));

    Student result = service.getById(1);

    assertEquals("Rahul", result.name);
}
@Test
void getById_shouldThrowException_whenStudentDoesNotExist() {

    when(repository.findById(99))
            .thenReturn(Optional.empty());

    assertThrows(
            StudentNotFoundException.class,
            () -> service.getById(99)
    );
}
}