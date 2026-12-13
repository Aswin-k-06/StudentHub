
package com.example.studentmanagement;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final DepartmentRepository departmentRepository;

    // Constructor injection
    public StudentService(
            StudentRepository repository,
            DepartmentRepository departmentRepository) {

        this.repository = repository;
        this.departmentRepository = departmentRepository;
    }

    // Add student with department
    @Transactional
    public Student addStudent(Student s, int departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Department not found"));

        s.setDepartment(department);

        return repository.save(s);
    }

    // Get all students
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    @Transactional(readOnly = true)
    public Student getById(int id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "There exists no record with id: " + id));
    }

    // Update student including department
    @Transactional
    public Student update(int id, Student st, int departmentId) {

        Student exist = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "There exists no record with id: " + id));

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Department not found"));

        exist.name = st.name;
        exist.age = st.age;
        exist.email = st.email;
        exist.setDepartment(department);

        return repository.save(exist);
    }

    // Delete student
    @Transactional
    public Student delete(int id) {

        Student del = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "There exists no record with id: " + id));

        repository.delete(del);

        return del;
    }

    // Update student age using JPQL
    @Transactional
    public int updateStudentAge(int id, int age) {
        return repository.updateStudentAge(id, age);
    }

    // Search students using custom JPQL
    @Transactional(readOnly = true)
    public List<Student> searchStudents(int age, String name, String domain) {
        return repository.searchStudents(age, name, domain);
    }

    // Get students younger than a given age
    @Transactional(readOnly = true)
    public List<Student> getStudentsYoungerThan(int age) {
        return repository.findByAgeLessThan(age);
    }

    // Get students between two ages
    @Transactional(readOnly = true)
    public List<Student> getStudentsBetweenAges(int minAge, int maxAge) {
        return repository.findByAgeBetween(minAge, maxAge);
    }

    // Sort students by age
    @Transactional(readOnly = true)
    public List<Student> getStudentsSortedByAge() {
        return repository.findAllByOrderByAgeAsc();
    }

    // Get students at least a given age
    @Transactional(readOnly = true)
    public List<Student> getStudentsAtLeastAge(int age) {
        return repository.findByAgeGreaterThanEqual(age);
    }

    // Get students older than a given age
    @Transactional(readOnly = true)
    public List<Student> getStudentsOlderThan(int age) {
        return repository.findByAgeGreaterThan(age);
    }

    // Search students by partial name
    @Transactional(readOnly = true)
    public List<Student> searchStudentsByName(String name) {
        return repository.findByNameContaining(name);
    }

    // Get students by exact name
    @Transactional(readOnly = true)
    public List<Student> getStudentsByName(String name) {
        return repository.findByName(name);
    }

    // Pagination and sorting
    @Transactional(readOnly = true)
    public Page<Student> getAllStudents(Pageable pageable) {
        return repository.findAll(pageable);
    }
}
