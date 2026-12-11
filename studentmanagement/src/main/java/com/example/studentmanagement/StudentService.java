
package com.example.studentmanagement;

import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class StudentService {
    @Transactional
    public int updateStudentAge(int id, int age) {
        return repository.updateStudentAge(id, age);
    }
    @Transactional(readOnly = true)
    public List<Student> searchStudents(int age, String name, String domain) {
        return repository.searchStudents(age, name, domain);
    }
    @Transactional(readOnly = true)
    public List<Student> getStudentsYoungerThan(int age) {
        return repository.findByAgeLessThan(age);
    }

    @Transactional(readOnly = true)
    public List<Student> getStudentsBetweenAges(int minAge, int maxAge) {
        return repository.findByAgeBetween(minAge, maxAge);
    }

    @Transactional(readOnly = true)
    public List<Student> getStudentsSortedByAge() {
        return repository.findAllByOrderByAgeAsc();
    }
    @Transactional(readOnly = true)
    public List<Student> getStudentsAtLeastAge(int age) {
        return repository.findByAgeGreaterThanEqual(age);
    }
    @Transactional(readOnly = true)
    public List<Student> getStudentsOlderThan(int age) {
        return repository.findByAgeGreaterThan(age);
    }
    @Transactional(readOnly = true)
    public List<Student> searchStudentsByName(String name) {
        return repository.findByNameContaining(name);
    }
    @Transactional(readOnly = true)
    public List<Student> getStudentsByName(String name) {
        return repository.findByName(name);
    }
    @Transactional(readOnly = true)
    public Page<Student> getAllStudents(Pageable pageable) {
        return repository.findAll(pageable);
    }
    public final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Student addStudent(Student s) {
        return repository.save(s);
    }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Student getById(int id) {
        return repository.findById(id).orElseThrow(()->
        new StudentNotFoundException("There exists no record with id :" + id));
    }

    @Transactional
    public Student update(int id, Student st) {

        Student exist = repository.findById(id).orElseThrow(()->
        new StudentNotFoundException("There exists no record with id :" + id));


        exist.name = st.name;
        exist.age = st.age;
        exist.email = st.email;

        return repository.save(exist);
    }

    @Transactional
    public Student delete(int id) {

        Student del = repository.findById(id).orElseThrow(()->
        new StudentNotFoundException("There exists no record with id :" + id));

        repository.delete(del);

        return del;
    }
}
