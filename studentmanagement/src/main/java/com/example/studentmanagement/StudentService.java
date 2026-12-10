
package com.example.studentmanagement;

import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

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
