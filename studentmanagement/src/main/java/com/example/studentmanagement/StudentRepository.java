
package com.example.studentmanagement;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByName(String name);
    List<Student> findByNameContaining(String name);
    List<Student> findByAgeGreaterThan(int age);
    List<Student> findByAgeGreaterThanEqual(int age);
    List<Student> findByAgeLessThan(int age);
    List<Student> findByAgeBetween(int minAge, int maxAge);
    List<Student> findAllByOrderByAgeAsc();
    @Query("""
       SELECT s FROM Student s
       WHERE s.age > :age
       AND s.name LIKE %:name%
       AND s.email LIKE %:domain
       """)
    List<Student> searchStudents(
            @Param("age") int age,
            @Param("name") String name,
            @Param("domain") String domain);
    @Modifying
    @Transactional
    @Query("UPDATE Student s SET s.age = :age WHERE s.id = :id")
    int updateStudentAge(@Param("id") int id, @Param("age") int age);
    }
    
