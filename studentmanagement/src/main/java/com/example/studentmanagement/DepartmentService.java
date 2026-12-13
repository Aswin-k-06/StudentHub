package com.example.studentmanagement;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public Department saveDepartment(Department department) {
        return repository.save(department);
    }

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }
    @Transactional(readOnly = true)
public Department getDepartmentById(int id) {
    return repository.findById(id)
            .orElseThrow(() ->
                    new IllegalArgumentException("Department not found"));
}
}