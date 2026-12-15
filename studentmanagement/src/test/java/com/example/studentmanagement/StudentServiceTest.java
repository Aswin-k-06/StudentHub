package com.example.studentmanagement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.mockito.Mockito.verify;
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
@Test
void addStudent_shouldSaveStudentWithDepartment() {

    Department department = new Department("Computer Science");
    department.setId(1);

    Student student = new Student();
    student.name = "Arjun";
    student.age = 21;
    student.email = "arjun@gmail.com";

    when(departmentRepository.findById(1))
            .thenReturn(Optional.of(department));

    when(repository.save(student))
            .thenReturn(student);

    Student result = service.addStudent(student, 1);

    assertEquals(department, result.getDepartment());
    assertEquals("Arjun", result.name);
}
@Test
void addStudent_shouldThrowException_whenDepartmentDoesNotExist() {

    Student student = new Student();
    student.name = "Arjun";
    student.age = 21;
    student.email = "arjun@gmail.com";

    when(departmentRepository.findById(99))
            .thenReturn(Optional.empty());

    assertThrows(
            IllegalArgumentException.class,
            () -> service.addStudent(student, 99)
    );
}
@Test
void update_shouldUpdateStudentSuccessfully() {

    Student existing = new Student();
    existing.id = 1;
    existing.name = "Rahul";
    existing.age = 20;
    existing.email = "rahul@gmail.com";

    Department department = new Department("Mechanical");
    department.setId(2);

    Student updated = new Student();
    updated.name = "Arjun";
    updated.age = 22;
    updated.email = "arjun@gmail.com";

    when(repository.findById(1))
            .thenReturn(Optional.of(existing));

    when(departmentRepository.findById(2))
            .thenReturn(Optional.of(department));

    when(repository.save(existing))
            .thenReturn(existing);

    Student result = service.update(1, updated, 2);

    assertEquals("Arjun", result.name);
    assertEquals(22, result.age);
    assertEquals("arjun@gmail.com", result.email);
    assertEquals(department, result.getDepartment());
}
@Test
void update_shouldThrowException_whenStudentDoesNotExist() {

    Student updated = new Student();
    updated.name = "Arjun";
    updated.age = 22;
    updated.email = "arjun@gmail.com";

    when(repository.findById(99))
            .thenReturn(Optional.empty());

    assertThrows(
            StudentNotFoundException.class,
            () -> service.update(99, updated, 2)
    );
}
@Test
void update_shouldThrowException_whenDepartmentDoesNotExist() {

    Student existing = new Student();
    existing.id = 1;
    existing.name = "Rahul";
    existing.age = 20;
    existing.email = "rahul@gmail.com";

    Student updated = new Student();
    updated.name = "Arjun";
    updated.age = 22;
    updated.email = "arjun@gmail.com";

    when(repository.findById(1))
            .thenReturn(Optional.of(existing));

    when(departmentRepository.findById(99))
            .thenReturn(Optional.empty());

    assertThrows(
            IllegalArgumentException.class,
            () -> service.update(1, updated, 99)
    );
}
@Test
void delete_shouldDeleteStudent_whenStudentExists() {

    Student student = new Student();
    student.id = 1;

    when(repository.findById(1))
            .thenReturn(Optional.of(student));

    service.delete(1);

    verify(repository).delete(student);
}
@Test
void delete_shouldThrowException_whenStudentDoesNotExist() {

    when(repository.findById(99))
            .thenReturn(Optional.empty());

    assertThrows(
            StudentNotFoundException.class,
            () -> service.delete(99)
    );
}
}